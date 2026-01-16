package com.backendapplication.backendapplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.backendapplication.backendapplication.Entites.CustomerEntity;
import com.backendapplication.backendapplication.Entites.InsuranceEntity;
import com.backendapplication.backendapplication.InsuranceRequestDTO.InsuranceRequestDTO;
import com.backendapplication.backendapplication.InsuranceResponseDTO.InsuranceResponseDTO;
import com.backendapplication.backendapplication.ModelMapper.ModelMapper.InsuranceMapper;
import com.backendapplication.backendapplication.ResourceNotFoundException.ResourceNotFoundException;
import com.backendapplication.backendapplication.repository.Customerrepository;
import com.backendapplication.backendapplication.repository.InsuranceRepository;

import jakarta.transaction.Transactional;

import static com.backendapplication.backendapplication.specification.InsuranceSpecification.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

@Service
public class insuranceService {

    @Autowired
    private InsuranceRepository insuranceRepository;

    @Autowired
    private Customerrepository customerRepository;

    @Autowired
    private InsuranceMapper insuranceMapper;

    // SAVE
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

    // DELETE
    public void deleteInsurance(Long insuranceId) {
        InsuranceEntity insurance = insuranceRepository.findById(insuranceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Insurance not found with id: " + insuranceId)
                );

        insuranceRepository.delete(insurance);
    }

    // GET ALL WITH PAGINATION + SORTING
    public Page<InsuranceResponseDTO> getInsurance(
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return insuranceRepository.findAll(pageable)
                .map(insuranceMapper::toResponseDTO);
    }

    // GET BY ID
    public InsuranceResponseDTO getInsuranceById(Long insuranceId) {
        InsuranceEntity entity = insuranceRepository.findById(insuranceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Insurance not found with id: " + insuranceId)
                );

        return insuranceMapper.toResponseDTO(entity);
    }

    // FILTER WITH PAGINATION
//     public Page<InsuranceResponseDTO> getInsuranceFilterByPolicNameAndStatus(
//             String policeNo,
//             String status,
//             int page,
//             int size
//     ) {
//         Pageable pageable = PageRequest.of(page, size);

//         Page<InsuranceEntity> result =
//                 insuranceRepository.findAllByPoliceNumberAndStatus(
//                         policeNo,
//                         status,
//                         pageable
//                 );

//         if (result.isEmpty()) {
//             throw new ResourceNotFoundException(
//                     "No insurance found for policyNumber=" + policeNo +
//                     " and status=" + status
//             );
//         }

//         return result.map(insuranceMapper::toResponseDTO);
//     }
   public InsuranceResponseDTO updateInsuranceInfoById(
        Long customerId,
        Long insuranceId,
        InsuranceRequestDTO dto
) {

    CustomerEntity customer = customerRepository.findById(customerId)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Customer not found with id " + customerId
        ));

    InsuranceEntity insurance = insuranceRepository.findById(insuranceId)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Insurance not found with id " + insuranceId
        ));

    // VERY IMPORTANT: ownership check
    if (!insurance.getCustomerEntity().getId().equals(customerId)) {
        throw new IllegalArgumentException("Insurance does not belong to this customer");
    }

    // Update only allowed fields
    insurance.setInsuranceType(dto.getInsuranceType());
    insurance.setCoverageAmt(dto.getCoverageAmt());
    insurance.setPremiumAmt(dto.getPremiumAmt());
    insurance.setStarDate(dto.getStartDate());
    insurance.setEndDate(dto.getEndDate());

    return insuranceMapper.toResponseDTO(insuranceRepository.save(insurance));
}
public Page<InsuranceResponseDTO> filterInsurance(
        String policyNumber,
        String status,
        BigDecimal minPremium,
        BigDecimal maxPremium,
        LocalDate startDate,
        int page,
        int size
) {

    Specification<InsuranceEntity> spec =
            Specification.where(hasPolicyNumber(policyNumber))
                    .and(hasStatus(status))
                    .and(premiumBetween(minPremium, maxPremium))
                    .and(startDateAfter(startDate));

    Pageable pageable = PageRequest.of(page, size);

    Page<InsuranceEntity> result =
            insuranceRepository.findAll(spec, pageable);

    if (result.isEmpty()) {
        throw new ResourceNotFoundException("No insurance found with given filters");
    }

    return result.map(insuranceMapper::toResponseDTO);
}
@Transactional
public InsuranceResponseDTO updateInsuranceInfoById1(
        Long customerId,
        Long insuranceId,
        InsuranceRequestDTO dto
) {
    CustomerEntity customer = customerRepository.findById(customerId)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Customer not found with id " + customerId
            ));

    InsuranceEntity insurance = insuranceRepository.findById(insuranceId)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Insurance not found with id " + insuranceId
            ));

    // FIRST WRITE
    insurance.setInsuranceType(dto.getInsuranceType());
    insuranceRepository.save(insurance); // flushes this change to DB

    // NOW THROW EXCEPTION
//     if (true) {
//         throw new RuntimeException("Simulated failure after first save");
//     }

    // SECOND WRITE (won't execute)
    insurance.setPremiumAmt(dto.getPremiumAmt());
    return insuranceMapper.toResponseDTO(insuranceRepository.save(insurance));
}


}
