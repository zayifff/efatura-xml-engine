package com.efatura.xml_engine.ubl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@XmlRootElement(name = "Invoice" , namespace = UblConstants.INVOICE)
@XmlAccessorType(XmlAccessType.FIELD)
public class UblInvoice {
    @XmlElement(name = "ID", namespace = UblConstants.CBC)
    private String id;
    @XmlElement(name = "IssueDate", namespace = UblConstants.CBC)
    private String issueDate;
    @XmlElement(name = "InvoiceTypeCode", namespace = UblConstants.CBC)
    private String invoiceTypeCode;
    @XmlElement(name = "DocumentCurrencyCode", namespace = UblConstants.CBC)
    private String documentCurrencyCode;
    @XmlElement(name = "AccountingSupplierParty", namespace = UblConstants.CAC)
    private SupplierParty supplierParty;
    @XmlElement(name = "AccountingCustomerParty", namespace = UblConstants.CAC)
    private CustomerParty customerParty;
    @XmlElement(name = "TaxTotal", namespace = UblConstants.CAC)
    private TaxTotal taxTotal;
    @XmlElement(name = "LegalMonetaryTotal", namespace = UblConstants.CAC)
    private MonetaryTotal monetaryTotal;
    @XmlElement(name = "InvoiceLine", namespace = UblConstants.CAC)
    private List<InvoiceLine> invoiceLines;
}
