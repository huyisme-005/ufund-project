package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.User;

/**
 * Test the User File DAO class
 * 
 * @author Toby Prescott
 */
@Tag("Persistence-tier")
public class UserFileDAOTest {

    private UserFileDAO userFileDAO;
    private ObjectMapper mockObjectMapper;
    private String filename = "src/test/data/test-users.json";

    @BeforeEach
    public void setup() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        userFileDAO = new UserFileDAO(filename, mockObjectMapper);
        new File(filename).delete(); // delete the file so that we start fresh
    }

    @Test
    public void testAddUser() throws IOException {
        // Setup
        User user = new User("testUser", "testPassword");

        // Mock the save method to do nothing
        doNothing().when(mockObjectMapper).writeValue(any(File.class), any(User[].class));

        // Invoke
        userFileDAO.addUser("testUser", "testPassword");

        // Analyze
        assertTrue(userFileDAO.userExists("testUser"));
        assertEquals(user.getUsername(), userFileDAO.getUser("testUser").getUsername());
    }

    @Test
    public void testCreateTakenUsername() throws IOException {
        userFileDAO.addUser("testUser", "testPassword");
        User user = userFileDAO.getUser("testUser");

        assertNotNull(userFileDAO.getUser("testUser"));
        assertEquals(user, userFileDAO.getUser("testUser"));

        try {
            userFileDAO.addUser("testUser", "newPassword");
        } catch (IllegalArgumentException exception) {
            assertEquals("Username already taken: testUser", exception.getMessage());
        }
    }

    @Test
    public void testGetUser() throws IOException {
        // Setup
        User user = new User("testUser", "test", false);
        userFileDAO.addUser("testUser", "test");

        // Invoke
        User retrievedUser = userFileDAO.getUser("testUser");

        // Analyze
        assertEquals(user.getUsername(), retrievedUser.getUsername());
    }

    @Test
    public void testUserExists() throws IOException {
        // Setup
        userFileDAO.addUser("testUser", "test");

        // Invoke & Analyze
        assertTrue(userFileDAO.userExists("testUser"));
        assertFalse(userFileDAO.userExists("nonExistentUser"));
    }

    @Test
    public void testGetAllUsers() throws IOException {
        // Setup
        userFileDAO.addUser("testUser1", "testOne");
        userFileDAO.addUser("testUser2", "testTwo");

        // Invoke
        User[] users = userFileDAO.getAllUsers();

        // Analyze
        assertEquals(2, users.length);
        assertTrue(users[0].getUsername().equals("testUser1") || users[1].getUsername().equals("testUser1"));
        assertTrue(users[0].getUsername().equals("testUser2") || users[1].getUsername().equals("testUser2"));
    }

    @Test
    public void testUpdateUser() throws IOException {
        userFileDAO.addUser("testUser", "test");

        User user = userFileDAO.getUser("testUser");

        assertNotNull(user);
        assertEquals("test", user.getPassword());
        assertEquals("testUser", user.getUsername());

        user.setPassword("newPassword");
        user.setUsername("newTestUser");
        userFileDAO.updateUser(user);

        User updatedUser = userFileDAO.getUser("newTestUser");

        assertNotNull(updatedUser);
        assertEquals("newPassword", updatedUser.getPassword());
        assertEquals("newTestUser", updatedUser.getUsername());
    }

    @Test
    public void testCorrectPassword() throws IOException {
        userFileDAO.addUser("testUser", "testPassword");

        assertTrue(userFileDAO.correctPassword("testUser", "testPassword"));
        assertFalse(userFileDAO.correctPassword("testUser", "WrongPassword"));  
        assertFalse(userFileDAO.correctPassword("NotReal", "testPassword"));
    }
}