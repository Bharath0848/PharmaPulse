package com.pharmapulse.util; 

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.pharmapulse.model.Medicine;
import com.pharmapulse.model.Sale;
import com.pharmapulse.model.User;

public class PDFGenerator {

    public static void generateBillPDF(Sale sale, Medicine med, User user, String filePath) throws Exception {
        PdfWriter writer = new PdfWriter(filePath);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        document.add(new Paragraph("PharmaPulse Pharmacy"));
        document.add(new Paragraph("Customer: " + user.getUsername()));
        document.add(new Paragraph("Medicine: " + med.getName()));
        document.add(new Paragraph("Quantity: " + sale.getQuantity()));
        document.add(new Paragraph("Total Price: $" + sale.getTotalPrice()));
        document.add(new Paragraph("Thank you for your purchase!"));

        document.close();
    }
}

