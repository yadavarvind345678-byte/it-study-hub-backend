package com.ithub.start.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SubjectCardDTO {

    
	private Long id;
    private String name;
    private String shortDescription;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getShortDescription() {
		return shortDescription;
	}
	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}
	public SubjectCardDTO(Long id, String name, String shortDescription) {
		super();
		this.id = id;
		this.name = name;
		this.shortDescription = shortDescription;
	}
}