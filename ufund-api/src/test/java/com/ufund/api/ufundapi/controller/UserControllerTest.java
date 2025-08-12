package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.persistence.CupboardDAO;
import com.ufund.api.ufundapi.persistence.UserFileDAO;

/**
 * Test the User Controller class
 * 
 */
public class UserControllerTest {
    private UserController userController;
    private UserFileDAO mockUserDAO;
    private CupboardDAO mockCupboardDAO;
    
    /**
     * Before each test, create a new UserController object and inject
     * a mock User DAO
     */
    @BeforeEach
    public void setupUserController() {
        mockUserDAO = mock(UserFileDAO.class);
        mockCupboardDAO = mock(CupboardDAO.class);
        userController = new UserController(mockUserDAO, mockCupboardDAO);
    }

    @Test
    public void testGetUser() {
        // Setup
        User user = new User("John", "BobbyIsTheBest", true);
        // When the same name is passed in, our mock User DAO will return null, simulating
        // no user found
        when(mockUserDAO.getUser(user.getUsername())).thenReturn(user);

        // Invoke
        ResponseEntity<User> response = userController.getUser(user.getUsername());

        // Analyze
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(user,response.getBody());
    }

    @Test
    public void testGetUserNotFound() {
        // Setup
        String userName = "Josh";
        // When the same name is passed in, our mock User DAO will return null, simulating
        // no user found
        when(mockUserDAO.getUser(userName)).thenReturn(null);

        // Invoke
        ResponseEntity<User> response = userController.getUser(userName);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
    }

    @Test
    public void testGetUserHandleException() {
        // Setup
        String userName = "John";
        // When the same name is passed in, our mock User DAO will return null, simulating
        // no user found
        when(mockUserDAO.getUser(userName)).thenThrow(new IllegalArgumentException());

        // Invoke
        ResponseEntity<User> response = userController.getUser(userName);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    @Test
    public void testCreateUser() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        User user = new User(username, password);
        // when userExists is called, return false simulating ability to successfully
        // create and save
        when(mockUserDAO.userExists(username)).thenReturn(false);
        password = mockUserDAO.hash(password);
        when(mockUserDAO.addUser(username, password)).thenReturn(user);

        // Invoke
        ResponseEntity<User> response = userController.createUser(username, password);

        // Analyze
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(user, response.getBody());
    }

    @Test
    public void testCreateUserConflict() throws IOException {
        // Setup
        String username = "ExistingUser";
        String password = "hello";

        // When userExists is called, return true simulating user already exists
        when(mockUserDAO.userExists(username)).thenReturn(true);

        // Invoke
        ResponseEntity<User> response = userController.createUser(username, password);

        // Analyze
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    public void testCreateUserError() throws IOException {
        // Setup
        String username = "ExistingUser";
        String password = "hello";

        // When userExists is called, return true simulating user already exists
        when(mockUserDAO.userExists(username)).thenReturn(false);
        
        // When addUser is called, simulate a thrown error
        when(mockUserDAO.addUser(username, mockUserDAO.hash(password))).thenThrow(new IOException());

        // Invoke
        ResponseEntity<User> response = userController.createUser(username, password);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testGetUsers() {
        // Setup
        User[] users = new User[2];
        users[0] = new User("Bobby", "BobbyIsTheBest", true);
        users[1] = new User("Larry", "LarrySucks", false);

        // When getUsers is called, return the users created above
        when(mockUserDAO.getAllUsers()).thenReturn(users);

        // Invoke
        ResponseEntity<User[]> response = userController.getUsers();

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(users, response.getBody());
    }

    @Test
    public void testGetUsersHandleException() throws IOException {
        // Setup
        // When getUsers is called, throw an IOException
        doThrow(new IllegalArgumentException()).when(mockUserDAO).getAllUsers();

        // Invoke
        ResponseEntity<User[]> response = userController.getUsers();

        // Analyze 
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testRemoveFromFundingBasket() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        int needId = 1;
        User user = new User(username, password);
        Need need = new Need(needId, "Need1", 1, 100, 50, false);
        user.addToFundingBasket(need);

        when(mockUserDAO.getUser(username)).thenReturn(user);

        // Invoke
        ResponseEntity<Void> response = userController.removeFromFundingBasket(username, needId);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testRemoveFromFundingBasketNotFound() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";
        int needId = 1;
        User user = new User(username, password);

        when(mockUserDAO.getUser(username)).thenReturn(user);

        // Invoke
        ResponseEntity<Void> response = userController.removeFromFundingBasket(username, needId);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testRemoveFromFundingBasketUserNotFound() throws IOException {
        // Setup
        String username = "Jon";

        when(mockUserDAO.getUser(username)).thenReturn(null);

        // Invoke
        ResponseEntity<Void> response = userController.removeFromFundingBasket(username, 1);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testRemoveFromFundingBasketHandleException() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";
        int needId = 1;
        User user = new User(username, password);
        Need need = new Need(needId, "Need1", 1, 100, 1000, false);
        user.addToFundingBasket(need);

        when(mockUserDAO.getUser(username)).thenReturn(user);
        doThrow(new IOException()).when(mockUserDAO).updateUser(user);

        // Invoke
        ResponseEntity<Void> response = userController.removeFromFundingBasket(username, needId);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testAddToFundingBasket() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        User user = new User(username, password);
        Need need = new Need(1, "Need1", 1, 100, 1000,false);

        when(mockUserDAO.getUser(username)).thenReturn(user);

        // Invoke
        ResponseEntity<Void> response = userController.addToFundingBasket(username, need);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testAddToFundingBasketNotFound() throws IOException {
        // Setup
        String username = "Jon";
        Need need = new Need(1, "Need1", 1, 100, 1000,false);

        when(mockUserDAO.getUser(username)).thenReturn(null);

        // Invoke
        ResponseEntity<Void> response = userController.addToFundingBasket(username, need);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testAddToFundingBasketHandleException() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        User user = new User(username, password);
        Need need = new Need(1, "Need1", 1, 100, 1000,false);

        when(mockUserDAO.getUser(username)).thenReturn(user);
        doThrow(new IOException()).when(mockUserDAO).updateUser(user);

        // Invoke
        ResponseEntity<Void> response = userController.addToFundingBasket(username, need);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testClearFundingBasket() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        User user = new User(username, password);
        Need need = new Need(1, "Need1", 1, 100, 1000, false);
        user.addToFundingBasket(need);

        when(mockUserDAO.getUser(username)).thenReturn(user);

        // Invoke
        ResponseEntity<Void> response = userController.clearFundingBasket(username);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testClearFundingBasketNotFound() throws IOException {
        // Setup
        String username = "Jon";

        when(mockUserDAO.getUser(username)).thenReturn(null);

        // Invoke
        ResponseEntity<Void> response = userController.clearFundingBasket(username);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testClearFundingBasketHandleException() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        User user = new User(username, password);
        Need need = new Need(1, "Need1", 1, 100, 50, false);
        user.addToFundingBasket(need);

        when(mockUserDAO.getUser(username)).thenReturn(user);
        doThrow(new IOException()).when(mockUserDAO).updateUser(user);

        // Invoke
        ResponseEntity<Void> response = userController.clearFundingBasket(username);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testGetUserBasket() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        User user = new User(username, password);
        List<Need> basket = new ArrayList<>();
        Need need1 = new Need(1, "Need1", 1, 100, 50,false);
        basket.add(need1);
        user.addToFundingBasket(basket.get(0));

        when(mockUserDAO.getUser(username)).thenReturn(user);
        when(mockCupboardDAO.getNeed(1)).thenReturn(need1);

        // Invoke
        ResponseEntity<List<Need>> response = userController.getUserBasket(username);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(basket, response.getBody());
    }

    @Test
    public void testGetUserBasketNotFound() throws IOException {
        // Setup
        String username = "Jon";

        when(mockUserDAO.getUser(username)).thenReturn(null);

        // Invoke
        ResponseEntity<List<Need>> response = userController.getUserBasket(username);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testGetUserBasketHandleExeption() throws IOException {
        // Setup
        String username = "Jon";

        when(mockUserDAO.getUser(username)).thenThrow(new IllegalArgumentException());

        // Invoke
        ResponseEntity<List<Need>> response = userController.getUserBasket(username);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testLoginUser() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        User user = new User(username, password);

        when(mockUserDAO.userExists(username)).thenReturn(true);
        password = mockUserDAO.hash(password);
        when(mockUserDAO.correctPassword(username, password)).thenReturn(true);
        when(mockUserDAO.getUser(username)).thenReturn(user);

        // Invoke
        ResponseEntity<User> response = userController.loginUser(username, password);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(user, response.getBody());
    }

    @Test
    public void testLoginUserNotFound() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        when(mockUserDAO.userExists(username)).thenReturn(false);

        // Invoke
        ResponseEntity<User> response = userController.loginUser(username, password);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testLoginUserError() throws IOException {
        // Setup
        String username = "Jon";
        String password = "hello";

        when(mockUserDAO.userExists(username)).thenReturn(true);
        password = mockUserDAO.hash(password);
        when(mockUserDAO.correctPassword(username, password)).thenReturn(true);
        when(mockUserDAO.getUser(username)).thenThrow(new IllegalArgumentException());

        // Invoke
        ResponseEntity<User> response = userController.loginUser(username, password);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}