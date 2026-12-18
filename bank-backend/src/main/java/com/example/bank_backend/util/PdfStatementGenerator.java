package com.example.bank_backend.util;

import com.example.bank_backend.entity.Account;
import com.example.bank_backend.entity.Transaction;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class PdfStatementGenerator {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public byte[] buildPdf(Account account, List<Transaction> transactions, LocalDateTime startDate, LocalDateTime endDate) {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Bank Title Header
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("DIGITAL BANKING ACCOUNT STATEMENT", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph(" "));

            // Account & Range Details
            Font infoFont = FontFactory.getFont(FontFactory.HELVETICA, 11);
            document.add(new Paragraph("Account Holder: " + account.getUser().getFullName(), infoFont));
            document.add(new Paragraph("Account Number: " + account.getAccountNumber(), infoFont));
            document.add(new Paragraph("Current Balance: ₹ " + account.getBalance(), infoFont));
            document.add(new Paragraph("Statement Period: " + startDate.format(DATE_FORMATTER) + " to " + endDate.format(DATE_FORMATTER), infoFont));

            document.add(new Paragraph(" "));

            // Table of Transactions
            PdfPTable table = new PdfPTable(5);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{3.0f, 2.5f, 2.0f, 2.0f, 3.5f});

            // Table Headers
            String[] headers = {"Date & Time", "Reference", "Type", "Amount", "Description"};
            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
            for (String header : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }

            // Populate Rows
            Font rowFont = FontFactory.getFont(FontFactory.HELVETICA, 9);
            for (Transaction tx : transactions) {
                table.addCell(new Phrase(tx.getTimestamp().format(DATE_FORMATTER), rowFont));
                table.addCell(new Phrase(tx.getTransactionReference(), rowFont));
                table.addCell(new Phrase(tx.getType().name(), rowFont));
                table.addCell(new Phrase("₹ " + tx.getAmount(), rowFont));
                table.addCell(new Phrase(tx.getDescription() != null ? tx.getDescription() : "-", rowFont));
            }

            document.add(table);
            document.close();

        } catch (DocumentException e) {
            throw new RuntimeException("Failed to generate PDF statement: " + e.getMessage(), e);
        }

        return out.toByteArray();
    }
}