package com.backendapplication.backendapplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backendapplication.backendapplication.InsuranceRequestDTO.InsuranceRequestDTO;
import com.backendapplication.backendapplication.InsuranceResponseDTO.InsuranceResponseDTO;
import com.backendapplication.backendapplication.Service.insuranceService;

@RestController
@RequestMapping("/insurance")
public class InsuranceController {

    @Autowired
    private insuranceService insuranceService;

    @PostMapping("/customer/{customerId}")
    public ResponseEntity<InsuranceResponseDTO> saveInsurance(
            @PathVariable Long customerId,
            @RequestBody InsuranceRequestDTO requestDTO) {

        return ResponseEntity.ok(
                insuranceService.saveInsurance(customerId, requestDTO)
        );
    }

    @DeleteMapping("/{insuranceId}")
    public ResponseEntity<Void> deleteInsurance(@PathVariable Long insuranceId) {
        insuranceService.deleteInsurance(insuranceId);
        return ResponseEntity.noContent().build();
    }
}
