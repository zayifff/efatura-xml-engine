package com.efatura.xml_engine.service;


import com.efatura.xml_engine.dto.XmlInvoiceItem;
import com.efatura.xml_engine.dto.XmlParseRequest;
import com.efatura.xml_engine.dto.XmlParseResponse;
import com.efatura.xml_engine.ubl.UblInvoice;
import jakarta.annotation.PostConstruct;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.StringReader;
import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Service
public class XmlParseService {

    private JAXBContext context;

    @PostConstruct
    private void init() throws Exception {
        this.context = JAXBContext.newInstance(UblInvoice.class);
    }

    public XmlParseResponse parseXml(XmlParseRequest request) throws Exception {
        Unmarshaller unmarshaller = context.createUnmarshaller();
        StringReader reader = new StringReader(request.xml());
        UblInvoice ublInvoice = (UblInvoice) unmarshaller.unmarshal(reader);

        return toParseResponse(ublInvoice);
    }

    private XmlParseResponse toParseResponse(UblInvoice ublInvoice) {
        XmlParseResponse response = new XmlParseResponse(ublInvoice.getId(),
                ublInvoice.getSupplierParty().getParty().getPartyName().getName(),
                ublInvoice.getCustomerParty().getParty().getPartyName().getName(),
                ublInvoice.getSupplierParty().getParty().getPartyIdentification().getId(),
                ublInvoice.getCustomerParty().getParty().getPartyIdentification().getId(),
                toXmlInvoiceItem(ublInvoice),
                ublInvoice.getMonetaryTotal().getLineExtensionAmount(),
                ublInvoice.getTaxTotal().getTaxAmount(),
                ublInvoice.getMonetaryTotal().getTaxInclusiveAmount(),
                LocalDate.parse(ublInvoice.getIssueDate()).atStartOfDay());
        return response;
    }

    private List<XmlInvoiceItem> toXmlInvoiceItem(UblInvoice ublInvoice) {
        return ublInvoice.getInvoiceLines().stream()
                .map(line -> new XmlInvoiceItem(
                        line.getItem().getName(),
                        line.getInvoicedQuantity().intValue(),
                        line.getPrice().getPriceAmount(),
                        line.getTaxTotal().getTaxSubtotals().get(0).getTaxCategory().getPercent(),
                        line.getTaxTotal().getTaxAmount(),
                        line.getLineExtensionAmount()))
                .toList();
    }

}

