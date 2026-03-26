package com.efatura.xml_engine.ubl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class TaxSubtotal {
    @XmlElement(name = "TaxableAmount", namespace = UblConstants.CBC)
    private BigDecimal taxableAmount;

    @XmlElement(name = "TaxAmount", namespace = UblConstants.CBC)
    private BigDecimal taxAmount;

    @XmlElement(name = "TaxCategory", namespace = UblConstants.CAC)
    private TaxCategory taxCategory;
}
