package com.highlander.property.service.dto;

import com.highlander.property.service.Model.Objective;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PropertyResponse {
	
    private Long id;
	
    private String name; 
	
	private Float areaSquareMeter;
	
    private Objective objective;
}
