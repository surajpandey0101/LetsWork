package com.example.serviceImple;

import org.springframework.stereotype.Service;

import com.example.entity.Invoice;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

@Service
public class PdfService {

	public String generateInvoicePdf(Invoice invoice) {

		String folderPath = "C:/invoices/";
		String fileName = "invoice_" + System.currentTimeMillis() + ".pdf";

		try {
			PdfWriter writer = new PdfWriter(folderPath + fileName);
			PdfDocument pdf = new PdfDocument(writer);
			Document document = new Document(pdf);

			document.add(new Paragraph("INVOICE"));
			document.add(new Paragraph("----------------------------"));

			document.add(new Paragraph("Customer Name: " + invoice.getCustomerName()));
			document.add(new Paragraph("Mobile: " + invoice.getMobile()));
			document.add(new Paragraph("Amount: " + invoice.getAmount()));
			document.add(new Paragraph("Date: " + invoice.getDate()));
			document.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}
}
