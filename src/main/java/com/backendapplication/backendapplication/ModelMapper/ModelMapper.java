package com.backendapplication.backendapplication.ModelMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.backendapplication.backendapplication.CustomerEntity.InsuranceEntity;
import com.backendapplication.backendapplication.InsuranceRequestDTO.InsuranceRequestDTO;
import com.backendapplication.backendapplication.InsuranceResponseDTO.InsuranceResponseDTO;
public class ModelMapper {

    @Mapper(componentModel = "spring")
public interface InsuranceMapper {

    // RequestDTO → Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customerEntity", ignore = true)
    InsuranceEntity toEntity(InsuranceRequestDTO dto);

    // Entity → ResponseDTO
    InsuranceResponseDTO toResponseDTO(InsuranceEntity entity);
}
}
