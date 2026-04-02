package com.example.serviceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Opportunity;
import com.example.repository.OpportunityRepo;
import com.example.service.OpportunityService;

@Service
public class OpportunityServiceImpl implements OpportunityService {

	@Autowired
	private OpportunityRepo opportunityRepo;

	@Override
	public void saveOpportunity(Opportunity opportunity) {
		opportunityRepo.save(opportunity);
	}

	@Override
	public List<Opportunity> getAllOpportunity() {
		List<Opportunity> all = opportunityRepo.findAll();
		return all;
	}

}
