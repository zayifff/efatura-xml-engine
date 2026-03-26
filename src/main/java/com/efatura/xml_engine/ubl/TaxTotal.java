package com.efatura.xml_engine.ubl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class TaxTotal {

    @XmlElement(name = "TaxAmount", namespace = UblConstants.CBC)
    private BigDecimal taxAmount;
    @XmlElement(name = "TaxSubtotal", namespace = UblConstants.CAC)
    private List<TaxSubtotal> taxSubtotals;
}
