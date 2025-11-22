package com.nour.employe.restControllers;


import com.nour.employe.config.Configuration;
import com.nour.employe.dto.APIResponseDto;
import com.nour.employe.dto.EmployeDto;
import com.nour.employe.service.EmployeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employes")
@AllArgsConstructor
public class EmployeController {
    private EmployeService employesService;

    @Autowired
    Configuration configuration;

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getEmployeById(@PathVariable("id")
                                                     Long id )
    {
        return  new ResponseEntity<APIResponseDto>(
                employesService.getEmployeById(id), HttpStatus.OK);
    }


    @GetMapping("/author")
    public  ResponseEntity<String> retrieveAuthorInfo() {
        return
                ResponseEntity.status(HttpStatus.OK)
                        .body(configuration.getName()+" "+configuration.getEmail() );
    }
}
