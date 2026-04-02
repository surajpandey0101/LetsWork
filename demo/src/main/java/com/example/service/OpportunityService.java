package com.example.service;

import java.util.List;

import com.example.entity.Opportunity;

public interface OpportunityService {

	void saveOpportunity(Opportunity opportunity);

	List<Opportunity> getAllOpportunity();

}
