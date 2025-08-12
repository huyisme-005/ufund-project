package com.ufund.api.ufundapi.controller;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.persistence.CupboardFileDAO;

/**
 * Test the Cupboard Controller class
 * 
 */
public class CupboardControllerTest {
    private CupboardController cupboardController;
    private CupboardFileDAO mockCupboardFileDAO;

    /**
     * Before each test, create a new CupboardController object and inject
     * a mock Need DAO
     */
    @BeforeEach
    public void setupCupboardController() {
        mockCupboardFileDAO = mock(CupboardFileDAO.class);
        cupboardController = new CupboardController(mockCupboardFileDAO);
    }

    @Test
    public void testGetNeed() throws IOException {  // getNeed may throw IOException
        // Setup
        Need need = new Need(99,"Lawyer",2,100,50,false);
        // When the same id is passed in, our mock Need DAO will return the Need object
        when(mockCupboardFileDAO.getNeed(need.getId())).thenReturn(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.getNeed(need.getId());

        // Analyze
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(need,response.getBody());
    }

    @Test
    public void testGetNeedNotFound() throws Exception { // createNeed may throw IOException
        // Setup
        int needId = 99;
        // When the same id is passed in, our mock Need DAO will return null, simulating
        // no need found
        when(mockCupboardFileDAO.getNeed(needId)).thenReturn(null);

        // Invoke
        ResponseEntity<Need> response = cupboardController.getNeed(needId);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
    }

    @Test
    public void testGetNeedHandleException() throws Exception { // createNeed may throw IOException
        // Setup
        int needId = 99;
        // When getNeed is called on the Mock Need DAO, throw an IOException
        doThrow(new IOException()).when(mockCupboardFileDAO).getNeed(needId);

        // Invoke
        ResponseEntity<Need> response = cupboardController.getNeed(needId);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    @Test
    public void testCreateNeed() throws IOException {  // createNeed may throw IOException
        // Setup
        Need need = new Need(99,"Attorney",3,100,50,false);
        // when createNeed is called, return true simulating successful
        // creation and save
        when(mockCupboardFileDAO.createNeed(need)).thenReturn(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.createNeed(need);

        // Analyze
        assertEquals(HttpStatus.CREATED,response.getStatusCode());
        assertEquals(need,response.getBody());
    }

    @Test
    public void testCreateNeedFailed() throws IOException {  // createNeed may throw IOException
        // Setup
        Need need = new Need(99,"Farmer",6,20,50,false);
        // when createNeed is called, return false simulating failed
        // creation and save
        when(mockCupboardFileDAO.createNeed(need)).thenReturn(null);

        // Invoke
        ResponseEntity<Need> response = cupboardController.createNeed(need);

        // Analyze
        assertEquals(HttpStatus.CONFLICT,response.getStatusCode());
    }

    @Test
    public void testCreateNeedHandleException() throws IOException {  // createNeed may throw IOException
        // Setup
        Need need = new Need(99,"Fisherman",8,2,50,false);

        // When createNeed is called on the Mock Need DAO, throw an IOException
        doThrow(new IOException()).when(mockCupboardFileDAO).createNeed(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.createNeed(need);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    @Test
    public void testUpdateNeed() throws IOException { // updateNeed may throw IOException
        // Setup
        Need need = new Need(99,"Boat",8,2,50,false);
        // when updateNeed is called, return true simulating successful
        // update and save
        when(mockCupboardFileDAO.updateNeed(need)).thenReturn(need);
        ResponseEntity<Need> response = cupboardController.updateNeed(need);
        need.setName("Bolt");

        // Invoke
        response = cupboardController.updateNeed(need);

        // Analyze
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(need,response.getBody());
    }

    @Test
    public void testUpdateNeedFailed() throws IOException {
        // Setup
        Need need = new Need(0, null, 0, 0,50,false);

        // When updateNeed is called, return true simulating successfull 
        when(mockCupboardFileDAO.updateNeed(need)).thenReturn(null);

        // Invoke
        ResponseEntity<Need> response = cupboardController.updateNeed(need);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testUpdateNeedHandleExpection() throws IOException {
        // Setup
        Need need = new Need(0, null, 0, 0,50,false);

        // When updateNeed is called, throw an IOException
        doThrow(new IOException()).when(mockCupboardFileDAO).updateNeed(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.updateNeed(need);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testGetNeeds() throws IOException {
        // Setup
        Need[] needs = new Need[2];
        needs[0] = new Need(0, "Sculptures", 1, 5000,50,false);
        needs[1] = new Need(1, "Marble", 2, 10000,50,false);

        // When getNeeds is called return the needs created above
        when(mockCupboardFileDAO.getNeeds()).thenReturn(needs);

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.getNeeds();

        // Analyze 
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(needs, response.getBody());
    }

    @Test
    public void testGetNeedsHandleExcpetion() throws IOException {
        // Setup
        // When getNeeds is called, throw an IOException
        doThrow(new IOException()).when(mockCupboardFileDAO).getNeeds();

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.getNeeds();

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testSearchNeeds() throws IOException {
        // Setup
        String searchString = "bl";
        Need[] needs = new Need[2];
        needs[0] = new Need(0, "Cable", 1, 5000,50,false);
        needs[1] = new Need(1, "Marble", 2, 10000,50,false);

        //When findNeeds is called with the search string, return the needs
        when(mockCupboardFileDAO.findNeeds(searchString)).thenReturn(needs);

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.searchNeeds(searchString);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(needs, response.getBody());
    }

    @Test
    public void testSearchNeedsHandleException() throws IOException {
        // Setup
        String searchString = "bl";

        // When searchNeed is called, throw an IOException
        doThrow(new IOException()).when(mockCupboardFileDAO).findNeeds(searchString);

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.searchNeeds(searchString);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    @Test
    public void testDeleteNeed() throws IOException { // deleteNeed may throw IOException
        // Setup
        int needID = 9;

        // when deleteNeed is called return true, simulating successful deletion
        when(mockCupboardFileDAO.deleteNeed(needID)).thenReturn(true);

        // Invoke
        ResponseEntity<Need> response = cupboardController.deleteNeed(needID);

        // Analyze
        assertEquals(HttpStatus.OK,response.getStatusCode());
    }

    @Test
    public void testDeleteNeedNotFound() throws IOException { // deleteNeed may throw IOException
        // Setup
        int needID = 99;
        // when deleteNeed is called return false, simulating failed deletion
        when(mockCupboardFileDAO.deleteNeed(needID)).thenReturn(false);

        // Invoke
        ResponseEntity<Need> response = cupboardController.deleteNeed(needID);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
    }

    @Test
    public void testDeleteNeedHandleException() throws IOException { // deleteNeed may throw IOException
        // Setup
        int needID = 99;
        // When deleteNeed is called on the Mock Cupboard DAO, throw an IOException
        doThrow(new IOException()).when(mockCupboardFileDAO).deleteNeed(needID);

        // Invoke
        ResponseEntity<Need> response = cupboardController.deleteNeed(needID);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    @Test
    public void testFulfillNeed() throws IOException {
        // Setup
        int needID = 99;
        Need need = new Need(needID, "Need1", 1, 100,50, false);
        when(mockCupboardFileDAO.getNeed(needID)).thenReturn(need);
        when(mockCupboardFileDAO.updateNeed(need)).thenReturn(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.fulfillNeed(needID);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(need, response.getBody());
        assertEquals(true, need.isFulfilled());
    }

    @Test
    public void testFulfillNeedNotFound() throws IOException {
        // Setup
        int needID = 99;
        when(mockCupboardFileDAO.getNeed(needID)).thenReturn(null);

        // Invoke
        ResponseEntity<Need> response = cupboardController.fulfillNeed(needID);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testFulfillNeedHandleException() throws IOException {
        // Setup
        int needID = 99;
        Need need = new Need(needID, "Need1", 1, 100, 50, false);
        when(mockCupboardFileDAO.getNeed(needID)).thenReturn(need);
        doThrow(new IOException()).when(mockCupboardFileDAO).updateNeed(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.fulfillNeed(needID);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}