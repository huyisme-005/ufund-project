package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.User;

/**
 * Implements the functionality for JSON file-based peristance for the storage of User entities
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of this
 * class and injects the instance into other classes as needed
 * 
 * @author Toby Prescott
 * @author Jason Ting
 * 
 */
@Component
public class UserFileDAO {

    private static final Logger LOG = Logger.getLogger(CupboardFileDAO.class.getName());

    /**
     * This is where we get the LOG.
     * 
     * @return LOG.
     */
    public static Logger getLOG() {
        return LOG;
    }

    private Map<String, User> users;
    private ObjectMapper objectMapper;
    private String filename;

    /**
     * Creates a User File Data Access Object
     * 
     * @param filename Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization and deserialization
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    public UserFileDAO(@Value("${users.file}") String filename, ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load(); // load the Users from the file
    }

    /**
     * Loads {@linkplain User users} from the JSON file into the map
     * <br>
     * 
     * @return true if the file was read successfully
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    private void load() throws IOException {
        users = new HashMap<>();

        // Deserializes the JSON objects from the file into an array of needs
        // readValue will throw an IOException if there's an issue with the file
        // or reading from the file
        File file = new File(filename);
        if (file.exists()) {
            User[] userArray = objectMapper.readValue(file, User[].class);
            for (User user : userArray) {
                users.put(user.getUsername(), user);
            }
        }
    }

    /**
     * Saves the {@linkplain User users} in the map to the JSON file
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    private void save() throws IOException {
        User[] userArray = users.values().toArray(new User[0]);
        objectMapper.writeValue(new File(filename), userArray);
    }

    /**
     * Adds a {@linkplain User user} to the map and saves the map to the file
     * 
     * @param username The The username of the {@link User user} to add
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    public User addUser(String username, String password) throws IOException {
        if (users.containsKey(username)) {
            throw new IllegalArgumentException("Username already taken: " + username);
        }
        else{
            User user = new User(username, password);
            users.put(user.getUsername(), user);
            save();
            return user;
        }
    }

    /**
     * Retrieves a {@linkplain User user} from the map
     * 
     * @param username The username of the {@link User user} to get
     * 
     * @return a {@link User user} object with the matching username
     * <br>
     * null if no {@link User user} with a matching username is found
     */
    public User getUser(String username) {
        return users.get(username);
    }

    /**
     * Checks if a {@linkplain User user} exists in the map
     * 
     * @param username The username to check
     * 
     * @return true if the {@link User user} exists, false otherwise
     */
    public boolean userExists(String username) {
        return users.containsKey(username);
    }

    /**
     * Retrieves all {@linkplain User users} from the map
     * 
     * @return an array of {@link User users}
     */
    public User[] getAllUsers() {
        Collection<User> usersCollection = users.values();
        return usersCollection.toArray(new User[0]);
    }

    /**
     * Updates a {@linkplain User user} in the map and saves the map to the file
     * 
     * @param user The {@link User user} to update
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    public void updateUser(User user) throws IOException {
        users.put(user.getUsername(), user);
        save();
    }
    
    /**
     * @param username: The username to be logged into
     * @param password: The password to be logged into
     * 
     * @return is the username matches the password
    */
    public boolean correctPassword(String username, String password) {
        return userExists(username) && password.equals(users.get(username).getPassword());
    }

    public String hash(String password) {
        int hash = 7;
        for(int i = 0; i < password.length(); i++) {
            hash = hash * 31 + password.charAt(i);
        }
        return String.valueOf(hash);
    }
    
}
