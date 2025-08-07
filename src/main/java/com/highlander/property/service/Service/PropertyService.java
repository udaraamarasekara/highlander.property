package com.highlander.property.service.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.highlander.property.service.Model.Property;
import com.highlander.property.service.Repository.PropertyRepository;
import com.highlander.property.service.dto.PropertyRequest;
import com.highlander.property.service.dto.PropertyResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PropertyService {
	private final PropertyRepository propertyRepository;
	public void createProperty(PropertyRequest propertyRequest){
		Property property = Property.builder()
		.name(propertyRequest.getName())
		.areaSquareMeter(propertyRequest.getAreaSquareMeter())
		.objective(propertyRequest.getObjective())
		.build();	
		propertyRepository.save(property);
		
   }
	
   public List<PropertyResponse> getAllProperties()
   {
	   
   }
}

