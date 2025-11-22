package com.nour.poste.service;

import com.nour.poste.dto.PosteDto;
import com.nour.poste.entities.Poste;
import com.nour.poste.repos.PosteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PosteServiceImpl implements PosteService {

    @Autowired
    PosteRepository posteRepository;

    @Override
    public PosteDto getPosteByCode(String code) {
        Poste pos = posteRepository.findByPosCode(code);
        PosteDto posteDto = new PosteDto(
                pos.getId(),
                pos.getPosName(),
                pos.getPosCode()
        );

        return posteDto;
    }

    }
