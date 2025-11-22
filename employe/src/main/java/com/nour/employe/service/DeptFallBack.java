package com.nour.employe.service;


import com.nour.employe.dto.PosteDto;
import org.springframework.stereotype.Component;

@Component
public class DeptFallBack implements APIClient {
    @Override
    public PosteDto getPosByCode(String posteCode) {
        return null;
    }
}