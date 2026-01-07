package com.backendapplication.backendapplication.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.backendapplication.backendapplication.Entites.InsuranceEntity;

@Repository
public interface InsuranceRepository extends JpaRepository<InsuranceEntity,Long> {

    List<InsuranceEntity> findByPoliceNumberAndStatus(String policeNo, String status);

    List<InsuranceEntity> findAllByPoliceNumberAndStatus(String policeNo, String status);

    
}
