package com.ufund.api.ufundapi.model;

import java.util.List;
import java.util.ArrayList;

/**
 * Represents a User entity
 * 
 * @author Toby Prescott
 * @author Jason Ting
 */

public class User {
    
    private String username;
    private String password; 
    private Boolean isManager;
    private List<Integer> fundingBasket;

    /**
     * Create a User with the given username and manager status
     * 
     * @param username The username of the user
     * @param isManager Whether the user is a manager
     *
     * 
     */
    public User(String username, String password, Boolean isManager) {
        this.username = username;
        this.password = password;
        this.isManager = isManager;
        this.fundingBasket = new ArrayList<>();
    }

    /**
     * Create a User with the given username
     * 
     * @param username The username of the user
     *
     * 
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.isManager = false;
        this.fundingBasket = new ArrayList<>();
    }

    /**
     * Default constructor for deserialization
     * 
     */
    public User() {
        this.fundingBasket = new ArrayList<>();
    }

    /**
     * Retrieves the username of the user
     * 
     * @return The username of the User
     */
    public String getUsername() {
        return username;
    }

    /**
     * Retrieves the password of the user
     * 
     * @return The password of the user
     */
    public String getPassword() {
        return password;
    }

    /**
     * Changes the username of the user
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Changes the password of the user
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Retrieves whether the user is a manager
     * 
     * @return Whether the user is a manager
     */
    public Boolean getIsManager() {
        return isManager;
    }

    /**
     * Changes whether the user is a manager
     */
    public void setIsManager(Boolean isManager) {
        this.isManager = isManager;
    }

    /**
     * Retrieves the funding basket of the user
     * 
     * @return The funding basket of the user
     */
    public List<Integer> getFundingBasket() {
        return fundingBasket;
    }

    /**
     * Changes the funding basket of the user
     */
    public void addToFundingBasket(Need need) {
        fundingBasket.add(need.getId());
    }

    /**
     * Adds a need to the funding basket
     */
    public void removeFromFundingBasket(Need need) {
        fundingBasket.remove(need.getId());
    }

    /**
     * Removes a need from the funding basket by its id
     * 
     * @param id The id of the need to remove
     * @return true if the need was removed, false otherwise
     */
    public boolean removeFromFundingBasketById(int id) {
        return fundingBasket.removeIf(need -> need == id);
    }

    /**
     * Clears the funding basket
     */
    public void clearFundingBasket() {
        fundingBasket.clear();
    }
    
}
