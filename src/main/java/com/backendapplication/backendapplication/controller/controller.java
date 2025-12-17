package com.backendapplication.backendapplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.backendapplication.backendapplication.CustomerEntity.CustomerEntity;
import com.backendapplication.backendapplication.Service.service;
import com.backendapplication.backendapplication.repository.repository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class controller {

    @Autowired
    private service wService;
   

    @GetMapping("/getInsurance")
    public ResponseEntity<?> getMethodName() {
        return wService.getOutput();
    }
    @PostMapping("/create-insurance")
    public ResponseEntity<?> postMethodName(@RequestBody CustomerEntity entity) {
        //TODO: process POST request
        
        return wService.createNewInsurance(entity);
    }
    @GetMapping("/getInsurance/{id}")
    public ResponseEntity<?> getMethodName(@PathVariable String id) {
        return wService.getOutputusingparam(id);
    }
    

    
    
    
}
