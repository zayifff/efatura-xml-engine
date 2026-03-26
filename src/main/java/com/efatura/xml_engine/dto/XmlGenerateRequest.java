package com.efatura.xml_engine.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record XmlGenerateRequest(String invoiceNumber, String senderName, String receiverName,
                                 String senderTaxNumber, String receiverTaxNumber, List<XmlInvoiceItem> items,
                                 BigDecimal totalAmount , BigDecimal totalVat, BigDecimal grandTotal, LocalDateTime createdAt) {
}
