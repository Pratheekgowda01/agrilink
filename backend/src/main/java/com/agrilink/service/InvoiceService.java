package com.agrilink.service;

import com.agrilink.entity.*;
import com.agrilink.repository.InvoiceRepository;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.*;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    @Value("${file.upload.dir}")
    private String uploadDir;

    @Async
    @Transactional
    public void generateInvoice(Order order) {
        try {
            String invoiceNumber = "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            double subtotal = order.getTotalAmount();
            double taxRate = 5.0;
            double taxAmount = subtotal * taxRate / 100;
            double totalAmount = subtotal + taxAmount;

            String pdfPath = generatePdf(order, invoiceNumber, subtotal, taxAmount, totalAmount);

            Invoice invoice = Invoice.builder()
                    .order(order)
                    .invoiceNumber(invoiceNumber)
                    .pdfUrl("/uploads/invoices/" + Paths.get(pdfPath).getFileName())
                    .subtotal(subtotal)
                    .taxAmount(taxAmount)
                    .totalAmount(totalAmount)
                    .taxRate(taxRate)
                    .build();

            invoiceRepository.save(invoice);

            // Invoice generated — email notification is handled by the caller
            // (PaymentController for online payments, OrderService for COD after OTP verification)
            log.info("Invoice {} generated for order {}", invoiceNumber, order.getOrderNumber());

        } catch (Exception e) {
            log.error("Failed to generate invoice for order {}: {}", order.getOrderNumber(), e.getMessage());
        }
    }

    private String generatePdf(Order order, String invoiceNumber, double subtotal,
                                double taxAmount, double totalAmount) throws DocumentException, IOException {
        Path invoiceDir = Paths.get(uploadDir, "invoices").toAbsolutePath().normalize();
        Files.createDirectories(invoiceDir);

        String filename = invoiceNumber + ".pdf";
        String filePath = invoiceDir.resolve(filename).toString();

        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        // Colors
        BaseColor green = new BaseColor(26, 107, 60);
        BaseColor lightGreen = new BaseColor(240, 250, 245);

        // Header
        Font titleFont = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD, BaseColor.WHITE);
        Font headerFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, green);
        Font normalFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.DARK_GRAY);
        Font boldFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.DARK_GRAY);

        // Title bar
        PdfPTable titleTable = new PdfPTable(1);
        titleTable.setWidthPercentage(100);
        PdfPCell titleCell = new PdfPCell(new Phrase("🌱 AgriLink - Invoice", titleFont));
        titleCell.setBackgroundColor(green);
        titleCell.setPadding(15);
        titleCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        titleCell.setBorder(Rectangle.NO_BORDER);
        titleTable.addCell(titleCell);
        document.add(titleTable);

        document.add(Chunk.NEWLINE);

        // Invoice details
        PdfPTable infoTable = new PdfPTable(2);
        infoTable.setWidthPercentage(100);
        infoTable.setSpacingBefore(10);

        addInfoRow(infoTable, "Invoice Number:", invoiceNumber, headerFont, normalFont);
        addInfoRow(infoTable, "Order Number:", "#" + order.getOrderNumber(), headerFont, normalFont);
        addInfoRow(infoTable, "Date:", order.getCreatedAt().format(DateTimeFormatter.ofPattern("dd MMM yyyy")), headerFont, normalFont);
        addInfoRow(infoTable, "Buyer:", order.getBuyer().getUser().getFullName(), headerFont, normalFont);
        addInfoRow(infoTable, "Farmer:", order.getFarmer().getFarmName(), headerFont, normalFont);
        addInfoRow(infoTable, "Delivery Address:", order.getDeliveryAddress(), headerFont, normalFont);
        document.add(infoTable);

        document.add(Chunk.NEWLINE);

        // Items table
        PdfPTable itemsTable = new PdfPTable(new float[]{3, 1, 1, 1});
        itemsTable.setWidthPercentage(100);
        itemsTable.setSpacingBefore(10);

        // Header row
        String[] headers = {"Product", "Qty", "Unit Price", "Total"};
        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h, new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE)));
            cell.setBackgroundColor(green);
            cell.setPadding(8);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            itemsTable.addCell(cell);
        }

        // Item rows
        for (OrderItem item : order.getOrderItems()) {
            itemsTable.addCell(createCell(item.getProductName() + " (" + item.getProductUnit() + ")", normalFont, lightGreen));
            itemsTable.addCell(createCenterCell(String.valueOf(item.getQuantity()), normalFont, lightGreen));
            itemsTable.addCell(createCenterCell("₹" + String.format("%.2f", item.getUnitPrice()), normalFont, lightGreen));
            itemsTable.addCell(createCenterCell("₹" + String.format("%.2f", item.getTotalPrice()), boldFont, lightGreen));
        }

        document.add(itemsTable);

        document.add(Chunk.NEWLINE);

        // Totals
        PdfPTable totalsTable = new PdfPTable(2);
        totalsTable.setWidthPercentage(50);
        totalsTable.setHorizontalAlignment(Element.ALIGN_RIGHT);

        addTotalRow(totalsTable, "Subtotal:", "₹" + String.format("%.2f", subtotal), normalFont, boldFont);
        addTotalRow(totalsTable, "Tax (5%):", "₹" + String.format("%.2f", taxAmount), normalFont, boldFont);

        PdfPCell totalLabelCell = new PdfPCell(new Phrase("TOTAL:", new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, green)));
        totalLabelCell.setBorder(Rectangle.TOP);
        totalLabelCell.setPadding(8);
        totalsTable.addCell(totalLabelCell);

        PdfPCell totalValueCell = new PdfPCell(new Phrase("₹" + String.format("%.2f", totalAmount),
                new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, green)));
        totalValueCell.setBorder(Rectangle.TOP);
        totalValueCell.setPadding(8);
        totalValueCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        totalsTable.addCell(totalValueCell);

        document.add(totalsTable);

        // Footer
        document.add(Chunk.NEWLINE);
        Paragraph footer = new Paragraph("Thank you for shopping with AgriLink - Supporting Farmers, Feeding India",
                new Font(Font.FontFamily.HELVETICA, 9, Font.ITALIC, BaseColor.GRAY));
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);

        document.close();
        return filePath;
    }

    private void addInfoRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
        labelCell.setBorder(Rectangle.NO_BORDER);
        labelCell.setPadding(4);
        table.addCell(labelCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(value, valueFont));
        valueCell.setBorder(Rectangle.NO_BORDER);
        valueCell.setPadding(4);
        table.addCell(valueCell);
    }

    private PdfPCell createCell(String text, Font font, BaseColor bg) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(bg);
        cell.setPadding(6);
        return cell;
    }

    private PdfPCell createCenterCell(String text, Font font, BaseColor bg) {
        PdfPCell cell = createCell(text, font, bg);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        return cell;
    }

    private void addTotalRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
        labelCell.setBorder(Rectangle.NO_BORDER);
        labelCell.setPadding(5);
        table.addCell(labelCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(value, valueFont));
        valueCell.setBorder(Rectangle.NO_BORDER);
        valueCell.setPadding(5);
        valueCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        table.addCell(valueCell);
    }
}
