package com.example.serviceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Lead;
import com.example.repository.LeadRepo;
import com.example.service.LeadService;

@Service
public class LeadServiceImpl implements LeadService {

	@Autowired
	private LeadRepo repo;

	@Override
	public void saveLead(Lead lead) {
		repo.save(lead);
	}

	@Override
	public List<Lead> getAllLeads() {
		List<Lead> all = repo.findAll();
		return all;
	}
}
