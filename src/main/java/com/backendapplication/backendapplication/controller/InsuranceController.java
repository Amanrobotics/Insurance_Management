package com.backendapplication.backendapplication.controller;

import java.util.List;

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

    @GetMapping("/get-All")
    public ResponseEntity<List<InsuranceResponseDTO>> getInsurance() {
        return ResponseEntity.ok(insuranceService.getInsurance());
    }

    @GetMapping("/singleInsurance/{insuranceId}")
    public ResponseEntity<InsuranceResponseDTO> getSingleInsurance(
            @PathVariable Long insuranceId) {

        return ResponseEntity.ok(
                insuranceService.getInsuranceById(insuranceId)
        );
    }

    @GetMapping("/singleInsurance")
    public ResponseEntity<List<InsuranceResponseDTO>> getSingleInsuranceFilter(
            @RequestParam String policeNumber,
            @RequestParam String status) {

        return ResponseEntity.ok(
                insuranceService.getInsuranceFilterByPolicNameAndStatus(policeNumber, status)
        );
    }
}
