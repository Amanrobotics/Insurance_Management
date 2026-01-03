package com.backendapplication.backendapplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.backendapplication.backendapplication.CustomerEntity.CustomerEntity;
import com.backendapplication.backendapplication.CustomerEntity.InsuranceEntity;
import com.backendapplication.backendapplication.CustomerRequestDTO.CustomerRequestDTO;
import com.backendapplication.backendapplication.Service.Customerservice;
import com.backendapplication.backendapplication.repository.Customerrepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class Cusomtercontroller {

    @Autowired
    private Customerservice wService;
   

    @GetMapping("/getInsurance")
    public ResponseEntity<?> getMethodName() {
        return wService.getOutput();
    }
    @PostMapping("/create-insurance")
    public ResponseEntity<?> postMethodName(@RequestBody CustomerRequestDTO entity) {
        //TODO: process POST request
        
        return wService.createNewInsurance(entity);
    }
    @GetMapping("/getInsurance/{id}")
    public ResponseEntity<?> getMethodName(@PathVariable String id) {
        return wService.getOutputusingparam(id);
    }
    @DeleteMapping("/deleteCustomer/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id){
        return wService.deleteCustomer(id);
    }
    @PutMapping("/updateCustomer/{id}")
    public ResponseEntity<?> updatEntityfields(@PathVariable Long id, @RequestBody CustomerRequestDTO entity) {
        return wService.updateCustomerDetail(id,entity);
    }
    @PatchMapping("/updateCustomer")
    public ResponseEntity<?> updatesingleField(@PathVariable Long id, @RequestBody CustomerRequestDTO entity) {
        return wService.updateCustomerDetail(id,entity);
    }
     
    
    
    
}
