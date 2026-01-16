package com.backendapplication.backendapplication.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.backendapplication.backendapplication.Entites.InsuranceEntity;

@Repository
public interface InsuranceRepository
        extends JpaRepository<InsuranceEntity, Long>,
                JpaSpecificationExecutor<InsuranceEntity> {
}
