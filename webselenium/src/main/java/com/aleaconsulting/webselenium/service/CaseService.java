package com.aleaconsulting.webselenium.service;

import java.util.List;
import com.aleaconsulting.webselenium.dto.response.CaseResponseDto;

public interface CaseService {

    List<CaseResponseDto> fetchAndStoreCases();
}
