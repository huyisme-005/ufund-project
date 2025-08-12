package com.ufund.api.ufundapi.controller;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.persistence.CupboardDAO;
import com.ufund.api.ufundapi.persistence.UserFileDAO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Handles the REST API requests for the User resource
 * <p>
 * {@literal @}RestController Spring annotation identifies this class as a REST API
 * method handler to the Spring framework
 * 
 * @author Toby Prescott
 */
@RestController
@RequestMapping("users")
public class UserController {
    private static final Logger LOG = Logger.getLogger(UserController.class.getName());
    private UserFileDAO userFileDAO;
    private CupboardDAO cupboardDAO;

    /**
     * Creates a REST API controller to respond to requests
     * 
     * @param userFileDAO The {@link UserFileDAO User File DAO} to perform CRUD operations
     * <br>
     * This dependency is injected by the Spring Framework
     * @param cupboardDao The {@link CupboardDAO Cupboard Data Access Object} to perform CRUD operations
     * <br>
     * This dependency is injected by the Spring Framework
     */
    public UserController(UserFileDAO userFileDAO, CupboardDAO cupboardDao) {
        this.userFileDAO = userFileDAO;
        this.cupboardDAO = cupboardDao;
    }

    /**
     * Responds to the GET request for a {@linkplain User user} for the given username
     * 
     * @param username The username used to locate the {@link User user}
     * 
     * @return ResponseEntity with {@link User user} object and HTTP status of OK if found<br>
     * ResponseEntity with HTTP status of NOT_FOUND if not found<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("/{username}")
    public ResponseEntity<User> getUser(@PathVariable String username) {
        LOG.info("GET /users/" + username);
        try {
            User user = userFileDAO.getUser(username);
            if (user != null)
                return new ResponseEntity<>(user, HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Responds to the GET request for the funding basket of a {@linkplain User user} for the given username
     * 
     * @param username The username used to locate the {@link User user}
     * 
     * @return ResponseEntity with {@link User user} object and HTTP status of OK if found<br>
     * ResponseEntity with HTTP status of NOT_FOUND if not found<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("/{username}/basket")
    public ResponseEntity<List<Need>> getUserBasket(@PathVariable String username) {
        LOG.info("GET /users/" + username + "/basket");
        try {
            User user = userFileDAO.getUser(username);
        if (user != null) {
            List<Need> basket = new ArrayList<Need>();
            for (int id : user.getFundingBasket()) {
                Need current = cupboardDAO.getNeed(id);
                if (current != null) {
                    basket.add(current);
                }
            }
            return new ResponseEntity<>(basket, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        } 
            catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Creates a {@linkplain User user} with the provided username and password
     * 
     * @param username - The name of the {@link User user} to create
     * @param password - The password of the {@link User user} to create
     * 
     * @return ResponseEntity with created {@link User user} object and HTTP status of CREATED<br>
     * ResponseEntity with HTTP status of CONFLICT if {@link User user} object already exists<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @PostMapping("/create/{username}/{password}")
    public ResponseEntity<User> createUser(@PathVariable String username, @PathVariable String password) {
        LOG.info("POST /users/create/" + username + "/" + password);
        try {
            if (userFileDAO.userExists(username)) {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
            User user = userFileDAO.addUser(username, userFileDAO.hash(password));
            return new ResponseEntity<>(user, HttpStatus.CREATED);
        } catch (IllegalArgumentException | IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Responds to the GET request for all {@linkplain User users}
     * 
     * @return ResponseEntity with array of {@link User users} objects (may be empty) and
     * HTTP status of OK<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("")
    public ResponseEntity<User[]> getUsers() {
        LOG.info("GET /users");
        try {
            User[] users = userFileDAO.getAllUsers();
            return new ResponseEntity<>(users, HttpStatus.OK);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/login/{username}/{password}")
    public ResponseEntity<User> loginUser(@PathVariable String username, @PathVariable String password) {
        LOG.info("POST /users/login/" + username + "/" + password);

        try{
            
            if(userFileDAO.correctPassword(username, userFileDAO.hash(password))){
                User user = userFileDAO.getUser(username);
                return new ResponseEntity<>(user, HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    

    /**
     * Responds to the POST request to add a {@linkplain Need need} to the funding basket
     * 
     * @param username The username of the {@link User user} to add the {@link Need need} to
     * @param need The {@link Need need} to add to the funding basket
     * 
     * @return ResponseEntity with HTTP status of OK if successful<br>
     * ResponseEntity with HTTP status of NOT_FOUND if the {@link User user} is not found<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @PostMapping("/{username}/basket")
    public ResponseEntity<Void> addToFundingBasket(@PathVariable String username, @RequestBody Need need){
        LOG.info("POST /users/" + username +"/basket "+need);
        try{
            User user = userFileDAO.getUser(username);
            if(user != null){
                user.addToFundingBasket(need);
                userFileDAO.updateUser(user);
                return new ResponseEntity<>(HttpStatus.OK);
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }catch(IOException e){
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Responds to the DELETE request to remove a {@linkplain Need need} from the funding basket
     * 
     * @param username The username of the {@link User user} to remove the {@link Need need} from
     * @param id The id of the {@link Need need} to remove from the funding basket
     * 
     * @return ResponseEntity with HTTP status of OK if successful<br>
     * ResponseEntity with HTTP status of NOT_FOUND if the {@link User user} is not found<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @DeleteMapping("/{username}/basket/{id}")
    public ResponseEntity<Void> removeFromFundingBasket(@PathVariable String username, @PathVariable int id) {
        LOG.info("DELETE /users/"+ username +"/basket " + id);

        try {
            User user = userFileDAO.getUser(username);
            if (user != null){
                boolean removed = user.removeFromFundingBasketById(id);
                if (removed) {
                    userFileDAO.updateUser(user);
                    return new ResponseEntity<>(HttpStatus.OK);
                } else {
                    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IOException e){
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Responds to the DELETE request to clear the funding basket
     * 
     * @param username The username of the {@link User user} to clear the funding basket
     * 
     * @return ResponseEntity with HTTP status of OK if successful<br>
     * ResponseEntity with HTTP status of NOT_FOUND if the {@link User user} is not found<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @DeleteMapping("/{username}/basket/clear")
    public ResponseEntity<Void> clearFundingBasket(@PathVariable String username) {
        LOG.info("DELETE /users/" + username + "/basket/clear");
        try {
            User user = userFileDAO.getUser(username);
            if (user != null) {
                user.clearFundingBasket();
                userFileDAO.updateUser(user);
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
