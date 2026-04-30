package com.aleaconsulting.webselenium.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.aleaconsulting.webselenium.model.CaseEntity;

@Repository
public interface CaseRepository extends JpaRepository<CaseEntity,Long>{
	
	Optional<CaseEntity> findByCaseNumber(String caseNumber);
	
	boolean existsByCaseNumber(String caseNumber);
}
