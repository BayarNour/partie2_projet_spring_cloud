package com.nour.poste;

import com.nour.poste.entities.Poste;
import com.nour.poste.repos.PosteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PosteMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PosteMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(PosteRepository posteRepository) {
        return args -> {
            posteRepository.save(Poste.builder()
                    .posName("Resource Humaine")
                    .posCode("RS")
                    .build());
            posteRepository.save(Poste.builder()
                    .posName("Marketing")
                    .posCode("MK")
                    .build());
        };
    }

}
