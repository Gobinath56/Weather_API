package com.example.weatherdata;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(
		scanBasePackages = "com.example.weatherdata"
)
@EntityScan(basePackages = "com.example.weatherdata.model")
@EnableJpaRepositories(basePackages = "com.example.weatherdata.repository")
public class WeatherdataApplication {

	public static void main(String[] args) {
		SpringApplication.run(WeatherdataApplication.class, args);
		System.out.println("✅ Weatherdata Application Started Successfully!");
	}

}
