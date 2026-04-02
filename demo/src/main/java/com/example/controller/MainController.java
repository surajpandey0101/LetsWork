package com.example.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.entity.Invoice;
import com.example.entity.Lead;
import com.example.entity.Opportunity;
import com.example.entity.User;
import com.example.service.InvoiceService;
import com.example.service.LeadService;
import com.example.service.OpportunityService;
import com.example.service.UserService;
import com.example.serviceImple.PdfService;

import jakarta.validation.Valid;

@Controller
public class MainController {

	@Autowired
	public UserService userService;

	@Autowired
	private LeadService leadService;

	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	private OpportunityService opportunityService;

	@Autowired
	private PdfService pdfService;

	@GetMapping("/login")
	public String login() {
		return "login";
	}

	@GetMapping("/dashboard")
	public String dashboard(Authentication auth) {

		String username = auth.getName();

		User user = userService.findByUserName(username);

		if (user.getRole().equals("ADMIN")) {
			return "admindashboard";
		} else if (user.getRole().equals("SALES_HEAD")) {
			return "salesheaddashboard";
		} else {
			return "salesdashboard";
		}
	}

	@GetMapping("/create-lead")
	public String createLeadPage(Model model) {
		model.addAttribute("lead", new Lead());
		return "create-lead";
	}

	@PostMapping("/save-lead")
	public String saveLead(@Valid @ModelAttribute("lead") Lead lead, BindingResult result, Model model) {
		if (result.hasErrors()) {
			return "create-lead";
		}

		leadService.saveLead(lead);
		return "redirect:/create-lead?success";
	}

	@GetMapping("/view-leads")
	public String viewLeads(Model model) {

		List<Lead> leads = leadService.getAllLeads();

		model.addAttribute("leads", leads);

		return "view-leads";
	}

	@GetMapping("/create-opportunity")
	public String createOpportunityPage(Model model) {
		model.addAttribute("opportunity", new Opportunity());
		return "create-opportunity";
	}

	@PostMapping("/save-opportunity")
	public String saveOpportunity(@ModelAttribute Opportunity opp) {
		opportunityService.saveOpportunity(opp);
		return "redirect:/create-opportunity?success";
	}

	@GetMapping("/view-opportunities")
	public String viewOpportunities(Model model) {
		model.addAttribute("opps", opportunityService.getAllOpportunity());
		return "view-opportunities";
	}

	@GetMapping("/view-invoices")
	public String viewInvoices(Model model) {

		List<Invoice> invoices = invoiceService.getAllInvoices();
		model.addAttribute("invoices", invoices);

		return "view-invoices";
	}

	@GetMapping("/send-invoice")
	public String sendInvoicePage(Model model) {
		model.addAttribute("invoice", new Invoice());
		return "send-invoice";
	}

	@PostMapping("/send-invoice")
	public String sendInvoice(@ModelAttribute Invoice invoice) {

		invoice.setDate(LocalDate.now());

		String fileName = pdfService.generateInvoicePdf(invoice);

		invoice.setFilePath(fileName);

		invoiceService.saveInvoice(invoice);

		return "redirect:/send-invoice?success";
	}

}
