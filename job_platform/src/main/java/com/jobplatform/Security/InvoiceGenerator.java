package com.jobplatform.Security;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.jobplatform.Entity.PaidSubscription;

public class InvoiceGenerator {

    public static ByteArrayInputStream generateInvoice(PaidSubscription sub) {
        Document doc = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(doc, out);
            doc.open();

            // Title Font
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);

            // Title
            Paragraph title = new Paragraph("Subscription Invoice", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            doc.add(title);
            doc.add(new Paragraph(" ")); // empty line

            // Table with 2 columns
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(80);
            table.setSpacingBefore(20);
            table.setSpacingAfter(20);

            // Add subscription info
            table.addCell("Subscription ID");
            table.addCell(sub.getId() != null ? sub.getId().toString() : "N/A");

            table.addCell("Plan Name");
            table.addCell(sub.getPlan() != null ? sub.getPlan().getPlanName().name() : "N/A");
            // Determine subscriber
            String subscriberType = sub.getEmployee() != null ? "Employee" : 
                                    sub.getRecruiter() != null ? "Recruiter" : "N/A";
            String subscriberName = sub.getEmployee() != null ? sub.getEmployee().getName() :
                                    sub.getRecruiter() != null ? sub.getRecruiter().getRecruitorName() : "N/A";
            Long subscriberId = sub.getEmployee() != null ? sub.getEmployee().getId() :
                                sub.getRecruiter() != null ? sub.getRecruiter().getId() : null;

            table.addCell("Subscriber Type");
            table.addCell(subscriberType);

            table.addCell("Subscriber Name");
            table.addCell(subscriberName);

            table.addCell("Subscriber ID");
            table.addCell(subscriberId != null ? subscriberId.toString() : "N/A");

            table.addCell("Amount");
            table.addCell(sub.getAmount() != null ? sub.getAmount().toString() : "N/A");

            table.addCell("Payment Status");
            table.addCell(sub.getPaymentStatus() != null ? sub.getPaymentStatus().toString() : "N/A");

            table.addCell("Start Date");
            table.addCell(sub.getStartDate() != null ? sub.getStartDate().toString() : "N/A");

            table.addCell("End Date");
            table.addCell(sub.getEndDate() != null ? sub.getEndDate().toString() : "N/A");

            doc.add(table);
            doc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}

