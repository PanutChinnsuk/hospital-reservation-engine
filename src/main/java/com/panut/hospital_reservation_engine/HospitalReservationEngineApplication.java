package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.infrastructure.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
@EnableScheduling
@EnableAsync
public class HospitalReservationEngineApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalReservationEngineApplication.class, args);




	}


	@Bean
	public CommandLineRunner manual() {
		return args -> {
			System.out.println("//////////////////////ENGINE STARTED///////////////////////////");
		};
	}

}
