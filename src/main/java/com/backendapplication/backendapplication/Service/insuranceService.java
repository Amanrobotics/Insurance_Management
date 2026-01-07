package com.backendapplication.backendapplication.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backendapplication.backendapplication.Entites.CustomerEntity;
import com.backendapplication.backendapplication.Entites.InsuranceEntity;
import com.backendapplication.backendapplication.InsuranceRequestDTO.InsuranceRequestDTO;
import com.backendapplication.backendapplication.InsuranceResponseDTO.InsuranceResponseDTO;
import com.backendapplication.backendapplication.ModelMapper.ModelMapper.InsuranceMapper;
import com.backendapplication.backendapplication.ResourceNotFoundException.ResourceNotFoundException;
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
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with id: " + customerId)
                );

        InsuranceEntity insurance = insuranceMapper.toEntity(dto);
        insurance.setCustomerEntity(customer);
        customer.getInsurance().add(insurance);

        return insuranceMapper.toResponseDTO(
                insuranceRepository.save(insurance)
        );
    }

    public void deleteInsurance(Long insuranceId) {
        InsuranceEntity insurance = insuranceRepository.findById(insuranceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Insurance not found with id: " + insuranceId)
                );

        insuranceRepository.delete(insurance);
    }

    public List<InsuranceResponseDTO> getInsurance() {
        return insuranceRepository.findAll()
                .stream()
                .map(insuranceMapper::toResponseDTO)
                .toList();
    }

    public InsuranceResponseDTO getInsuranceById(Long insuranceId) {
        InsuranceEntity entity = insuranceRepository.findById(insuranceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Insurance not found with id: " + insuranceId)
                );

        return insuranceMapper.toResponseDTO(entity);
    }

    public List<InsuranceResponseDTO> getInsuranceFilterByPolicNameAndStatus(
            String policeNo, String status) {

        List<InsuranceEntity> entities =
                insuranceRepository.findAllByPoliceNumberAndStatus(policeNo, status);

        if (entities.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No insurance found for policyNumber=" + policeNo + " and status=" + status
            );
        }

        return entities.stream()
                .map(insuranceMapper::toResponseDTO)
                .toList();
    }
}
