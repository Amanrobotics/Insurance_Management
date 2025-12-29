package com.backendapplication.backendapplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.backendapplication.backendapplication.CustomerEntity.CustomerEntity;
import com.backendapplication.backendapplication.CustomerEntity.InsuranceEntity;
import com.backendapplication.backendapplication.repository.InsuranceRepository;
import com.backendapplication.backendapplication.repository.Customerrepository;

@Service
public class insuranceService {
    @Autowired
    private InsuranceRepository repository2;
    @Autowired
    private Customerrepository repository;
     public ResponseEntity<?> saveInsurance(Long Customer_id,InsuranceEntity insuranceEntity) {
        try {
            if (insuranceEntity == null) {
                return ResponseEntity.status(400).body("Enteries are missing");
            }
            InsuranceEntity newInsuranceEntity = new InsuranceEntity(insuranceEntity.getInsuranceType(),
                    insuranceEntity.getPoliceNumber(), insuranceEntity.getPremiumAmt(),
                    insuranceEntity.getCoverageAmt(), insuranceEntity.getStarDate(), insuranceEntity.getEndDate(),
                    insuranceEntity.getStatus());
            repository2.save(newInsuranceEntity);
            CustomerEntity customerEntity=repository.findById(Customer_id).orElse(null);
            customerEntity.getInsurance().add(newInsuranceEntity);  
            newInsuranceEntity.setCustomerEntity(customerEntity);
            repository2.save(newInsuranceEntity);
            return ResponseEntity.status(200).body(newInsuranceEntity);
        } catch (Exception e) {
            // TODO: handle exception
            return ResponseEntity.status(400).body("Enteries are missing");
        }
    }
public ResponseEntity<?> deleteInsurance(Long Insurace_id){
    try {
        InsuranceEntity insuranceEntity=repository2.findById(Insurace_id).orElse(null);
        if(insuranceEntity==null){
            return ResponseEntity.status(400).body("Invalid Id");
        }
        repository2.delete(insuranceEntity);
        return ResponseEntity.status(204).body("Deleted Successfully");
    } catch (Exception e) {
         return ResponseEntity.status(400).body("Invalid Id");
    }
}
}
