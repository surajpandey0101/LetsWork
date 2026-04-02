package com.example.service;

import java.util.List;

import com.example.entity.Invoice;

public interface InvoiceService {
	void saveInvoice(Invoice invoice);

	List<Invoice> getAllInvoices();
}
