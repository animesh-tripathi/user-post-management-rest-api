package com.animesh;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringbootOneToManyApiApplication {
    @Bean
    public ModelMapper getModelMapper(){
        return new ModelMapper();
    }
	public static void main(String[] args) {
		SpringApplication.run(SpringbootOneToManyApiApplication.class, args);
	}

}
