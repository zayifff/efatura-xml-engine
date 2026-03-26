package com.efatura.xml_engine.ubl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class InvoiceLine {
    @XmlElement(name = "ID", namespace = UblConstants.CBC)
    private String id;
    @XmlElement(name = "InvoicedQuantity", namespace = UblConstants.CBC)
    private BigDecimal invoicedQuantity;
    @XmlElement(name = "LineExtensionAmount", namespace = UblConstants.CBC)
    private BigDecimal lineExtensionAmount;
    @XmlElement(name = "TaxTotal", namespace = UblConstants.CAC)
    private TaxTotal taxTotal;
    @XmlElement(name = "Item", namespace = UblConstants.CAC)
    private Item item;
    @XmlElement(name = "Price", namespace = UblConstants.CAC)
    private Price price;
}
