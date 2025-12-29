package com.backendapplication.backendapplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.backendapplication.backendapplication.CustomerEntity.InsuranceEntity;
import com.backendapplication.backendapplication.Service.insuranceService;

@RestController
public class InsuranceController {

    @Autowired
    private insuranceService wService;

    @PostMapping("/saveCustomerInsurace/{id}")
    public ResponseEntity<?>  postMethodName(@PathVariable Long id ,@RequestBody InsuranceEntity entity) {
        return wService.saveInsurance(id, entity);
    }
    @DeleteMapping("/deleteCustomerInsurace/{id}")
        public ResponseEntity<?> deleteCustomerEntity(@PathVariable Long id){
            return wService.deleteInsurance(id);
        }
    }

