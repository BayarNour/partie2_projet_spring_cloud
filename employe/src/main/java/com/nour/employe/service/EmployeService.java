package com.nour.employe.service;

import com.nour.employe.dto.APIResponseDto;
import com.nour.employe.dto.EmployeDto;

public interface EmployeService {
    APIResponseDto getEmployeById(Long id);
}
