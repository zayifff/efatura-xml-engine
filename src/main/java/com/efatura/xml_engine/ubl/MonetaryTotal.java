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
public class MonetaryTotal {
    @XmlElement(name = "LineExtensionAmount", namespace = UblConstants.CBC)
    private BigDecimal lineExtensionAmount;
    @XmlElement(name = "TaxExclusiveAmount", namespace = UblConstants.CBC)
    private BigDecimal taxExclusiveAmount;
    @XmlElement(name = "TaxInclusiveAmount", namespace = UblConstants.CBC)
    private BigDecimal taxInclusiveAmount;
    @XmlElement(name = "PayableAmount", namespace = UblConstants.CBC)
    private BigDecimal payableAmount;
}
