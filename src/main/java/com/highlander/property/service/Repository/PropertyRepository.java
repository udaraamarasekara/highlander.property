package com.highlander.property.service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.highlander.property.service.Model.Property;

public interface PropertyRepository extends JpaRepository<Property,Long> {

}
