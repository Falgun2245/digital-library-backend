package com.libraryManagementApp;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

import static java.lang.System.out;

@EnableRetry
@SpringBootApplication
public class LibraryManagementApplication {

	public static void main(String[] args) {

		Dotenv dotenv = Dotenv.load();

		System.setProperty("USER_NAME",dotenv.get("USER_NAME"));
		System.setProperty("DB_PASSWORD",dotenv.get("DB_PASSWORD"));

		SpringApplication.run(LibraryManagementApplication.class, args);
		out.println("My Library Management Application is Connected With Postgresql Database..");
	}
}