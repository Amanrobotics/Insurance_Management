package com.backendapplication.backendapplication.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.backendapplication.backendapplication.CustomerEntity.CustomerEntity;
import com.backendapplication.backendapplication.CustomerEntity.InsuranceEntity;
import com.backendapplication.backendapplication.CustomerRequestDTO.CustomerRequestDTO;
import com.backendapplication.backendapplication.CustomerResponseDTO.CustomerResponseDTO;
import com.backendapplication.backendapplication.InsuranceResponseDTO.InsuranceResponseDTO;
import com.backendapplication.backendapplication.repository.InsuranceRepository;
import com.backendapplication.backendapplication.repository.Customerrepository;

@Service
public class Customerservice {
    @Autowired
    private Customerrepository repository;
    

    public ResponseEntity<?> getOutput() {
        // TODO Auto-generated method stub
        List<CustomerEntity> getOutput = repository.findAll();
        if (getOutput.isEmpty()) {
            return ResponseEntity.status(400).body("Bad Request");
        }
        return ResponseEntity.status(200).body(getOutput);
    }

    public ResponseEntity<?> createNewInsurance(CustomerRequestDTO customerEntity) {
        try {
            if (customerEntity == null) {
                return ResponseEntity.status(400).body("Input field error");
            }
            CustomerEntity newCustomerEntity = new CustomerEntity(customerEntity.getFirstName(),
                    customerEntity.getLastName(), customerEntity.getEmailId());
            repository.save(newCustomerEntity);
            return ResponseEntity.status(201).body(mapToResponseDTO(newCustomerEntity));
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Input field error");
        }

    }

    public ResponseEntity<?> getOutputusingparam(String email) {
        // TODO Auto-generated method stub
        CustomerEntity getOutput = repository.findByemailId(email);
        if (getOutput == null) {
            return ResponseEntity.status(400).body("Bad Request");
        }
        return ResponseEntity.status(200).body(getOutput);
    }
    public ResponseEntity<?> deleteCustomer(Long id){
        try {
            CustomerEntity customerEntity=repository.findById(id).orElse(null);
            if(customerEntity==null){
                return ResponseEntity.status(400).body("Wrong or invalid no cause user is not there for the given id");
            }
            repository.delete(customerEntity);
            return ResponseEntity.status(204).body("Customer deleted Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Error finding the id");
        }
    }
    public ResponseEntity<?> updateCustomerDetails(Long id ,CustomerRequestDTO customerEntity){
        try {
            CustomerEntity customerEntity2=repository.findById(customerEntity.getId()).orElse(null);
            if(customerEntity2==null){
                return ResponseEntity.status(400).body("Invalid cusomter data entered");
            }
            customerEntity2.setEmailId(customerEntity.getEmailId());
            customerEntity2.setFirstName(customerEntity.getFirstName());
            repository.save(customerEntity2);
            return ResponseEntity.status(200).body(mapToResponseDTO(customerEntity2));
        } catch (Exception e) {
             return ResponseEntity.status(400).body("Invalid cusomter data entered");
        }
    }
     public ResponseEntity<?> updateCustomerDetail(Long id ,CustomerRequestDTO customerEntity){
        try {
            CustomerEntity customerEntity2=repository.findById(id).orElse(null);
            if(customerEntity2==null){
                return ResponseEntity.status(400).body("Invalid cusomter data entered");
            }
            customerEntity2.setEmailId(customerEntity.getEmailId());
            repository.save(customerEntity2);
            return ResponseEntity.status(200).body(mapToResponseDTO(customerEntity2));
        } catch (Exception e) {
             return ResponseEntity.status(400).body("Invalid cusomter data entered");
        }
    }
       private CustomerResponseDTO mapToResponseDTO(CustomerEntity entity) {
        CustomerResponseDTO dto = new CustomerResponseDTO();
        dto.setId(entity.getId());
        dto.setEmailId(entity.getEmailId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        return dto;
    }
   }
