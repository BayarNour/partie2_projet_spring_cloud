package com.nour.employe.service;

import com.nour.employe.dto.APIResponseDto;
import com.nour.employe.dto.EmployeDto;
import com.nour.employe.dto.PosteDto;
import com.nour.employe.entities.Employe;
import com.nour.employe.repos.EmployeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class EmployeServiceImpl implements EmployeService {
    //private WebClient webClient;
    private EmployeRepository employeRepository;

    private APIClient apiClient;

    @Override
    public  APIResponseDto getEmployeById(Long id) {
        Employe employe = employeRepository.findById(id).get();


//        PosteDto posteDto = webClient.get()
//                .uri("http://localhost:9090/api/postes/" +
//                        employe.getPosCode())
//                .retrieve()
//                .bodyToMono(PosteDto.class)
//                .block();
        PosteDto posteDto = apiClient.getPosByCode(employe.getPosCode());
        String dname;
        if (posteDto == null)
            dname="NOT AVAILABLE";
        else
            dname = posteDto.getPosName();

        EmployeDto employeDto =  new EmployeDto(
                employe.getId(),
                employe.getFirstName(),
                employe.getLastName(),
                employe.getPosCode(),
                dname


        );


        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setEmployeDto(employeDto);
        apiResponseDto.setPosteDto(posteDto);

        return apiResponseDto;
    }

    }
