package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Opportunity;

@Repository
public interface OpportunityRepo extends JpaRepository<Opportunity, Long> {

}
