package com.backendapplication.backendapplication.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.backendapplication.backendapplication.CustomerEntity.InsuranceEntity;

@Repository
public interface InsuranceRepository extends CrudRepository<InsuranceEntity,Long> {

    
}
