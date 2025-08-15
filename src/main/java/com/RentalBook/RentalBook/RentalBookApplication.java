package com.RentalBook.RentalBook;

import com.RentalBook.RentalBook.model.User;
import com.RentalBook.RentalBook.model.enums.Gender;
import com.RentalBook.RentalBook.model.enums.Role;
import com.RentalBook.RentalBook.model.enums.Status;
import com.RentalBook.RentalBook.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

@SpringBootApplication
public class RentalBookApplication {

	public static void main(String[] args) {
		SpringApplication.run(RentalBookApplication.class, args);
	}

//	@Bean
//	public User insertAdmin(UserRepository userRepository) {
//		BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//		User user = new User();
//		user.setFirstName("thameer");
//		user.setSecondName("mussa");
//		user.setLastName("said");
//		user.setUsername("thameeryy");
//		user.setPassword(passwordEncoder.encode("admin123"));
//		user.setEmail("thameeryy@gmail.com");
//		user.setPhoneNumber("0773800065");
//		user.setAddress("bububu");
//		user.setGender(Gender.MALE);
//		user.setDateOfBirth(LocalDate.of(1996, 12, 10));
//		user.setRole(Role.ADMIN);
//		user.setStatus(Status.isActive);
//		user.setCreatedAt(LocalDateTime.now());
//		user.setUpdatedAt(LocalDateTime.now());
//		return userRepository.save(user);
//	}

@Bean
public CommandLineRunner insertAdmin(UserRepository userRepository) {
	return args -> {
		String email = "thameeryy@gmail.com";

		if (!userRepository.existsByEmail(email)) {
			BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
			User user = new User();
			user.setFirstName("thameer");
			user.setSecondName("mussa");
			user.setLastName("said");
			user.setUsername("thameeryy");
			user.setPassword(passwordEncoder.encode("admin123"));
			user.setEmail(email);
			user.setPhoneNumber("0773800065");
			user.setAddress("bububu");
			user.setGender(Gender.MALE);
			user.setDateOfBirth(LocalDate.of(1996, 12, 10));
			user.setRole(Role.ADMIN);
			user.setStatus(Status.isActive);
			user.setCreatedAt(LocalDateTime.now());
			user.setUpdatedAt(LocalDateTime.now());

			userRepository.save(user);
			System.out.println("Admin inserted.");
		} else {
			System.out.println("Admin with email already exists. Skipping insert.");
		}
	};
}
	@Bean
	public JavaMailSender getJavaMailSender() {
		JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
		mailSender.setHost("smtp.gmail.com");
		mailSender.setPort(587);

		mailSender.setUsername("thameeryy@gmail.com");
		mailSender.setPassword("mfowhboiwixmwhbc");

		Properties props = mailSender.getJavaMailProperties();
		props.put("mail.transport.protocol", "smtp");
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.debug", "true");

		return mailSender;
	}


//	@Bean
//	public PasswordEncoder passwordEncoder(){
//		return new BCryptPasswordEncoder();
//	}

}