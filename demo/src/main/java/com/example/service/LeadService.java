package com.example.service;

import java.util.List;

import com.example.entity.Lead;

public interface LeadService {

	void saveLead(Lead lead);

	List<Lead> getAllLeads();
}
