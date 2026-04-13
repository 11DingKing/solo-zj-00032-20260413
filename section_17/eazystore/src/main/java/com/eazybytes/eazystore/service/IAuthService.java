package com.eazybytes.eazystore.service;

import com.eazybytes.eazystore.dto.LoginRequestDto;
import com.eazybytes.eazystore.dto.LoginResponseDto;
import com.eazybytes.eazystore.dto.RegisterRequestDto;
import org.springframework.http.ResponseEntity;

public interface IAuthService {

    ResponseEntity<LoginResponseDto> login(LoginRequestDto loginRequestDto);

    ResponseEntity<?> register(RegisterRequestDto registerRequestDto);
}
