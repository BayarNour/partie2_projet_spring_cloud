package com.nour.poste.restControllers;


import com.nour.poste.config.Configuration;
import com.nour.poste.dto.PosteDto;
import com.nour.poste.service.PosteService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/poste")

public class PosteController {
    private PosteService posteService;

//    @Value("${build.version}")
//    private String buildVersion;
//
//
//    @Autowired
//    Configuration configuration;

    public PosteController(PosteService posteService){
        this.posteService=posteService;
    }


    @GetMapping("{code}")
    public ResponseEntity<PosteDto> getDepByCode(@PathVariable("code")
                                                      String code )
    {
        return  new ResponseEntity<PosteDto>(
                posteService.getPosteByCode(code),
                HttpStatus.OK);
    }




//    @GetMapping("/version")
//    public ResponseEntity<String> version()
//    {
//        return
//                ResponseEntity.status(HttpStatus.OK).body(buildVersion);
//    }
//
//
//    @GetMapping("/author")
//    public  ResponseEntity<String> retrieveAuthorInfo() {
//        return
//                ResponseEntity.status(HttpStatus.OK)
//                        .body(configuration.getName()+" "+configuration.getEmail() );
//    }

}
