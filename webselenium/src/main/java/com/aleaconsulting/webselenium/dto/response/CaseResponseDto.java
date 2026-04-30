package com.aleaconsulting.webselenium.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CaseResponseDto {

    private String title;
    private String caseNumber;
    
	
	public CaseResponseDto() {
		super();
	}
    
	public CaseResponseDto(String title, String caseNumber) {
		super();
		this.title = title;
		this.caseNumber = caseNumber;
	}

	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getCaseNumber() {
		return caseNumber;
	}
	public void setCaseNumber(String caseNumber) {
		this.caseNumber = caseNumber;
	}
    
    

}

