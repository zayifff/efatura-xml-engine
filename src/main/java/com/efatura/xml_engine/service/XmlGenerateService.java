package com.efatura.xml_engine.service;

import com.efatura.xml_engine.dto.XmlGenerateRequest;
import com.efatura.xml_engine.dto.XmlInvoiceItem;
import com.efatura.xml_engine.ubl.*;
import jakarta.annotation.PostConstruct;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.StringWriter;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@RequiredArgsConstructor
@Service
public class XmlGenerateService {

    private JAXBContext context;

    @PostConstruct
    public void init() throws JAXBException {
        this.context = JAXBContext.newInstance(UblInvoice.class);
    }

    public String generateXml(XmlGenerateRequest request) throws Exception {

        UblInvoice ublInvoice = toUblInvoice(request);

        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        StringWriter writer = new StringWriter();
        marshaller.marshal(ublInvoice, writer);
        String xml = writer.toString();

        return xml;
    }

    private UblInvoice toUblInvoice(XmlGenerateRequest request) {
        return UblInvoice.builder()
                .id(request.invoiceNumber())
                .issueDate(request.createdAt().toLocalDate().toString())
                .invoiceTypeCode("SATIS")
                .documentCurrencyCode("TRY")
                .supplierParty(buildSupplierParty(request))
                .customerParty(buildCustomerParty(request))
                .taxTotal(buildTaxTotal(request))
                .monetaryTotal(buildMonetaryTotal(request))
                .invoiceLines(buildInvoiceLines(request))
                .build();
    }

    private List<InvoiceLine> buildInvoiceLines(XmlGenerateRequest request) {
        return IntStream.range(0, request.items().size())
                .mapToObj(i -> {
                    XmlInvoiceItem item = request.items().get(i);
                    return InvoiceLine.builder()
                            .id(String.valueOf(i + 1))
                            .invoicedQuantity(BigDecimal.valueOf(item.quantity()))
                            .lineExtensionAmount(item.lineTotal())
                            .item(Item.builder()
                                    .name(item.description())
                                    .build())
                            .price(Price.builder()
                                    .priceAmount(item.unitPrice())
                                    .build())
                            .taxTotal(TaxTotal.builder()
                                    .taxAmount(item.vatAmount())
                                    .taxSubtotals(List.of(TaxSubtotal.builder()
                                            .taxableAmount(item.lineTotal())
                                            .taxAmount(item.vatAmount())
                                            .taxCategory(TaxCategory.builder()
                                                    .percent(item.vatRate())
                                                    .build())
                                            .build()))
                                    .build())
                            .build();
                })
                .collect(Collectors.toList());
    }

    private MonetaryTotal buildMonetaryTotal(XmlGenerateRequest request) {
        return MonetaryTotal.builder()
                .lineExtensionAmount(request.totalAmount())
                .taxExclusiveAmount(request.totalAmount())//totalamount is already without vat
                .taxInclusiveAmount(request.grandTotal())//grandotal = totalamount + vat
                .payableAmount(request.grandTotal())
                .build();
    }

    private TaxTotal buildTaxTotal(XmlGenerateRequest request) {

        List<TaxSubtotal> subtotals = request.items().stream()
                .collect(Collectors.groupingBy(XmlInvoiceItem::vatRate))
                .entrySet().stream()
                .map(entry ->{
                    BigDecimal rate = entry.getKey();
                    List<XmlInvoiceItem> groupItems= entry.getValue();

                    BigDecimal taxableAmount = groupItems.stream()
                            .map(XmlInvoiceItem::lineTotal)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    BigDecimal taxAmount = groupItems.stream()
                            .map(XmlInvoiceItem::vatAmount)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    return TaxSubtotal.builder()
                            .taxableAmount(taxableAmount)
                            .taxAmount(taxAmount)
                            .taxCategory(TaxCategory.builder()
                                    .percent(rate)
                                    .build())
                            .build();
                }).collect(Collectors.toList());

        return TaxTotal.builder()
                .taxAmount(request.totalVat())
                .taxSubtotals(subtotals)
                .build();

    }

    private CustomerParty buildCustomerParty(XmlGenerateRequest request) {
        return CustomerParty.builder()
                .party(Party.builder()
                        .partyIdentification(PartyIdentification.builder()
                                .id(request.receiverTaxNumber())
                                .build())
                        .partyName(PartyName.builder()
                                .name(request.receiverName())
                                .build())
                        .build())
                .build();
    }

    private SupplierParty buildSupplierParty(XmlGenerateRequest request) {
        return SupplierParty.builder()
                .party(Party.builder()
                        .partyIdentification(PartyIdentification.builder()
                                .id(request.senderTaxNumber())
                                .build())
                        .partyName(PartyName.builder()
                                .name(request.senderName())
                                .build())
                        .build())
                .build();
    }

}
