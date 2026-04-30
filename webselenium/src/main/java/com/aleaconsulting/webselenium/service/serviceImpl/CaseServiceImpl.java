package com.aleaconsulting.webselenium.service.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aleaconsulting.webselenium.dto.response.CaseResponseDto;
import com.aleaconsulting.webselenium.model.CaseEntity;
import com.aleaconsulting.webselenium.repository.CaseRepository;
import com.aleaconsulting.webselenium.service.CaseService;
import com.aleaconsulting.webselenium.util.SeleniumUtil;


@Service
public class CaseServiceImpl implements CaseService {

    @Autowired
    private CaseRepository caseRepository;

    @Override
	public List<CaseResponseDto> fetchAndStoreCases() {
		List<Map<String, String>> data = SeleniumUtil.fetchData();

		List<CaseEntity> entities = new ArrayList<>();
		List<CaseResponseDto> responseDtos = new ArrayList<>();
		for (Map<String, String> map : data) {
			String caseNumber = map.get("caseNumber");
			String title = map.get("title");
			if (!caseRepository.existsByCaseNumber(caseNumber)) {

				CaseEntity entity = new CaseEntity();
				entity.setCaseTitle(map.get(title));
				entity.setCaseNumber(map.get(caseNumber));

				entities.add(entity);
			}

			responseDtos.add(new CaseResponseDto(map.get("caseNumber"), map.get("title")));

		}
		caseRepository.saveAll(entities);
		return responseDtos;
	}
}
