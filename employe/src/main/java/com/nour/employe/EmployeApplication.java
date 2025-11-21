package com.nour.employe;

import com.nour.employe.entities.Employe;
import com.nour.employe.repos.EmployeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;
@EnableFeignClients
@SpringBootApplication
public class EmployeApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeApplication.class, args);
	}


    @Bean
    CommandLineRunner commandLineRunner(EmployeRepository employeRepository) {
        return args -> {
           employeRepository.save(Employe.builder()
                    .firstName("Nour")
                    .lastName("bayar")
                    .posCode("RS")
                    .build());

        };
}

    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }
}
