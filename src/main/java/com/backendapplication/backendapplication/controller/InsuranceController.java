package com.backendapplication.backendapplication.controller;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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

    // SAVE
    @PostMapping("/customer/{customerId}")
    public ResponseEntity<InsuranceResponseDTO> saveInsurance(
            @PathVariable Long customerId,
            @RequestBody InsuranceRequestDTO requestDTO) {

        return ResponseEntity.ok(
                insuranceService.saveInsurance(customerId, requestDTO)
        );
    }

    // DELETE
    @DeleteMapping("/{insuranceId}")
    public ResponseEntity<Void> deleteInsurance(@PathVariable Long insuranceId) {
        insuranceService.deleteInsurance(insuranceId);
        return ResponseEntity.noContent().build();
    }

    // GET ALL (PAGINATED)
    @GetMapping("/get-all")
    public ResponseEntity<Page<InsuranceResponseDTO>> getInsurance(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return ResponseEntity.ok(
                insuranceService.getInsurance(page, size, sortBy, direction)
        );
    }

    // GET BY ID
    @GetMapping("/{insuranceId}")
    public ResponseEntity<InsuranceResponseDTO> getSingleInsurance(
            @PathVariable Long insuranceId) {

        return ResponseEntity.ok(
                insuranceService.getInsuranceById(insuranceId)
        );
    }

    // FILTER (PAGINATED)
//     @GetMapping("/filter")
//     public ResponseEntity<Page<InsuranceResponseDTO>> getInsuranceFilter(
//             @RequestParam String policeNumber,
//             @RequestParam String status,
//             @RequestParam(defaultValue = "0") int page,
//             @RequestParam(defaultValue = "10") int size
//     ) {
//         return ResponseEntity.ok(
//                 insuranceService.getInsuranceFilterByPolicNameAndStatus(
//                         policeNumber, status, page, size
//                 )
//         );
//     }
  @PutMapping("/customers/{customerId}/insurances/{insuranceId}")
public ResponseEntity<?> updateInsurance(
        @PathVariable Long customerId,
        @PathVariable Long insuranceId,
        @RequestBody InsuranceRequestDTO dto
) {
        try {
             return ResponseEntity.ok(
        insuranceService.updateInsuranceInfoById1(customerId, insuranceId, dto));  
        } catch (Exception e) {
                // TODO: handle exception
                 e.printStackTrace(); 
                return ResponseEntity.status(500).body(e.getMessage());
        }
}
@GetMapping("/filter")
public ResponseEntity<Page<InsuranceResponseDTO>> filterInsurance(
        @RequestParam(required = false) String policyNumber,
        @RequestParam(required = false) String status,
        @RequestParam(required = false) BigDecimal minPremium,
        @RequestParam(required = false) BigDecimal maxPremium,
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
) {
    return ResponseEntity.ok(
            insuranceService.filterInsurance(
                    policyNumber,
                    status,
                    minPremium,
                    maxPremium,
                    startDate,
                    page,
                    size
            )
    );
}

}
