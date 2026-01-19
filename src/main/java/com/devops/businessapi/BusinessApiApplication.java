package com.devops.businessapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for Business Management REST API application.
 * This application provides RESTful services for managing users, orders, and transactions.
 */
@SpringBootApplication
public class BusinessApiApplication {

  /**
   * Main method to start the Spring Boot application.
   *
   * @param args command line arguments
   */
  public static void main(String[] args) {
    SpringApplication.run(BusinessApiApplication.class, args);
  }
}
