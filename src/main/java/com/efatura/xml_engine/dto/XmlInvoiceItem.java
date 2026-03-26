package com.efatura.xml_engine.dto;

import java.math.BigDecimal;

public record XmlInvoiceItem(String description, Integer quantity, BigDecimal unitPrice,
                             BigDecimal vatRate, BigDecimal vatAmount, BigDecimal lineTotal) {
}
