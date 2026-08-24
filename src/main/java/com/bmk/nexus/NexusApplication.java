package com.bmk.nexus;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class NexusApplication {

	public static void main(String[] args) {
		SpringApplication.run(NexusApplication.class, args);
	}


	@Bean
	CommandLineRunner generatePasswordHash(PasswordEncoder passwordEncoder) {
		return args -> {
			String hash = passwordEncoder.encode("123456");
			System.out.println(hash);
		};
	}
}
