package com.backendapplication.backendapplication.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.backendapplication.backendapplication.Entites.CustomerEntity;

@Repository
public interface Customerrepository extends JpaRepository<CustomerEntity,Long>{
    
    @Query("select u  from CustomerEntity u where u.emailId=:email")
    CustomerEntity findByemailId(@Param("email") String email);
    Optional<CustomerEntity> findByEmailId(String emailId);
}
