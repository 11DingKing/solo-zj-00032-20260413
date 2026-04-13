package com.eazybytes.eazystore.mapper;

import com.eazybytes.eazystore.dto.ProfileResponseDto;
import com.eazybytes.eazystore.dto.RegisterRequestDto;
import com.eazybytes.eazystore.dto.UserDto;
import com.eazybytes.eazystore.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(uses = AddressMapper.class)
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    @Mapping(source = "customerId", target = "userId")
    @Mapping(target = "roles", expression = "java(mapRolesToRolesString(customer))")
    UserDto toUserDto(Customer customer);

    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "customerId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Customer toEntity(RegisterRequestDto registerRequestDto);

    ProfileResponseDto toProfileResponseDto(Customer customer);

    default String mapRolesToRolesString(Customer customer) {
        if (customer == null || customer.getRoles() == null) {
            return null;
        }
        return customer.getRoles().stream()
                .map(role -> role.getName())
                .reduce((a, b) -> a + "," + b)
                .orElse(null);
    }
}
