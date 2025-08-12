package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * The unit test suite for the User class
 * 
 * @author Toby Prescott
 */
@Tag("Model-tier")
public class UserTest {
    
    @Test
    public void testCreateUser() {
        // Setup
        String name = "TestUser";
        String password = "hello";
        Boolean isManager = true;

        // Invoke
        User user = new User(name, password, isManager);

        // Analyze
        assertEquals(name, user.getUsername());
        assertEquals(isManager, user.getIsManager());
    }

    @Test
    public void testSetUsername() {
        // Setup
        String initialUsername = "TestName";
        String expectedUsername = "NewName";
        String password = "hello";

        User user = new User(initialUsername, password, false);

        // Invoke
        user.setUsername(expectedUsername);

        // Analyze
        assertEquals(expectedUsername, user.getUsername());
    }

    @Test
    public void testSetIsManager() {
        // Setup
        User user = new User("TestName", "TestPassword", false);

        // Invoke
        user.setIsManager(true);

        // Analyze
        assertTrue(user.getIsManager());

        // Invoke
        user.setIsManager(false);

        // Analyze
        assertFalse(user.getIsManager());
    }
}
