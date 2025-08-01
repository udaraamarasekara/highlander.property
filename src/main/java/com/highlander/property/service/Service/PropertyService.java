package com.highlander.property.service.Service;

import org.springframework.stereotype.Service;

import com.highlander.property.service.Model.Property;
import com.highlander.property.service.dto.PropertyRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PropertyService {
	
	public void createProperty(PropertyRequest propertyRequest){
		Property property = Property.builder()
		.name(propertyRequest.getName())
		.areaSquareMeter(propertyRequest.getAreaSquareMeter())
		.objective(propertyRequest.getObjective())
		.build()	
   }
}

