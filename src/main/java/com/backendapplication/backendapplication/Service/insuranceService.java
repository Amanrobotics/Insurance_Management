package com.backendapplication.backendapplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backendapplication.backendapplication.CustomerEntity.CustomerEntity;
import com.backendapplication.backendapplication.CustomerEntity.InsuranceEntity;
import com.backendapplication.backendapplication.InsuranceRequestDTO.InsuranceRequestDTO;
import com.backendapplication.backendapplication.InsuranceResponseDTO.InsuranceResponseDTO;
import com.backendapplication.backendapplication.ModelMapper.ModelMapper.InsuranceMapper;
import com.backendapplication.backendapplication.repository.Customerrepository;
import com.backendapplication.backendapplication.repository.InsuranceRepository;

@Service
public class insuranceService {

    @Autowired
    private InsuranceRepository insuranceRepository;

    @Autowired
    private Customerrepository customerRepository;

    @Autowired
    private InsuranceMapper insuranceMapper;

    public InsuranceResponseDTO saveInsurance(Long customerId, InsuranceRequestDTO dto) {

        CustomerEntity customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // DTO → Entity (MapStruct)
        InsuranceEntity insurance = insuranceMapper.toEntity(dto);

        insurance.setCustomerEntity(customer);
        customer.getInsurance().add(insurance);

        InsuranceEntity saved = insuranceRepository.save(insurance);

        // Entity → ResponseDTO (MapStruct)
        return insuranceMapper.toResponseDTO(saved);
    }

    public void deleteInsurance(Long insuranceId) {
        InsuranceEntity insurance = insuranceRepository.findById(insuranceId)
                .orElseThrow(() -> new RuntimeException("Insurance not found"));

        insuranceRepository.delete(insurance);
    }
}
