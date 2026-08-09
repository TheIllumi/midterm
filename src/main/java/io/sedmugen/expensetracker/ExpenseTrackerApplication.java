package io.sedmugen.expensetracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application entry point for the Expense Tracker REST API service.
 *
 * @author Saad Mughal
 * @version 1.0.0
 */
@SpringBootApplication
public class ExpenseTrackerApplication {

    /**
     * Bootstraps and launches the Spring Boot application context.
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(ExpenseTrackerApplication.class, args);
    }
}

