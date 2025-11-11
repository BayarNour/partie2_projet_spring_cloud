package com.nour.poste.service;

import com.nour.poste.dto.PosteDto;

public interface PosteService {
    PosteDto getPosteByCode(String code);
}
