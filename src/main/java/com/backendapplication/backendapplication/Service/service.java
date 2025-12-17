package com.backendapplication.backendapplication.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.backendapplication.backendapplication.CustomerEntity.CustomerEntity;
import com.backendapplication.backendapplication.repository.repository;

@Service
public class service {
     @Autowired
    private repository repository;

public ResponseEntity<?> getOutput() {
        // TODO Auto-generated method stub
        List<CustomerEntity> getOutput=repository.findAll();
        if(getOutput.isEmpty()){
            return ResponseEntity.status(400).body("Bad Request");
        }
        return ResponseEntity.status(200).body(getOutput);
    }
    public ResponseEntity<?> createNewInsurance(CustomerEntity customerEntity){
       try {
        if(customerEntity==null){
                return ResponseEntity.status(400).body("Input field error");
        }
        CustomerEntity newCustomerEntity=new CustomerEntity(customerEntity.getFirstName(),customerEntity.getLastName(),customerEntity.getEmailId());
        repository.save(newCustomerEntity);
        return ResponseEntity.status(201).body(newCustomerEntity);
    } catch (Exception e) {
        return ResponseEntity.status(400).body("Input field error");
       }

    }
    public ResponseEntity<?> getOutputusingparam(String email) {
        // TODO Auto-generated method stub
        CustomerEntity getOutput=repository.findByemailId(email);
        if(getOutput==null){
            return ResponseEntity.status(400).body("Bad Request");
        }
        return ResponseEntity.status(200).body(getOutput);
    }
}
