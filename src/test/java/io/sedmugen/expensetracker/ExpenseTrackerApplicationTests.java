package io.sedmugen.expensetracker;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Integration test verifying that the Spring application context loads without errors.
 */
@SpringBootTest
@ActiveProfiles("h2")
class ExpenseTrackerApplicationTests {

    /**
     * Asserts that the Spring Boot application context initializes successfully.
     */
    @Test
    void contextLoads() {
    }
}

