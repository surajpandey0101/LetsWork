package com.example.serviceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Invoice;
import com.example.repository.InvoiceRepository;
import com.example.service.InvoiceService;

@Service
public class InvoiceServiceImpl implements InvoiceService {

	@Autowired
	private InvoiceRepository repo;

	@Override
	public void saveInvoice(Invoice invoice) {
		repo.save(invoice);
	}

	@Override
	public List<Invoice> getAllInvoices() {
		return repo.findAll();
	}

}
