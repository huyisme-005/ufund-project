package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ufund.api.ufundapi.model.Message;
import com.ufund.api.ufundapi.persistence.MessageFileDAO;

public class MessageControllerTest {
    private MessageController messageController;
    private MessageFileDAO mockMessageFileDAO;

    /**
     * Before each test, create a new MessageController object and inject
     * a mock Message DAO
     */
    @BeforeEach
    public void setupMessageController() {
        mockMessageFileDAO = mock(MessageFileDAO.class);
        //mockUserFileDAO = mock(UserFileDAO.class);
        messageController = new MessageController(mockMessageFileDAO);
    }


    @Test
    public void testGetMessages() throws IOException {
        // Setup
        Message[] messages = new Message[2];
        messages[0] = new Message(1, "Message1", "Sugar",false);
        messages[1] = new Message(1, "Message2", "Spice",false);

        // When getMessages is called return the messages created above
        when(mockMessageFileDAO.getMessages()).thenReturn(messages);

        // Invoke
        ResponseEntity<Message[]> response = messageController.getMessages();

        // Analyze 
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(messages, response.getBody());
    }

    @Test
    public void testGetMessagesHandleExcpetion() throws IOException {
        // Setup
        // When getMessages is called, throw an IOException
        doThrow(new IllegalArgumentException()).when(mockMessageFileDAO).getMessages();

        // Invoke
        ResponseEntity<Message[]> response = messageController.getMessages();

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testCreateMessage() throws IOException {
        // Setup
        Message message = new Message(1, "Message1", "Sugar",false);

        // When createMessage is called return the message created above
        when(mockMessageFileDAO.createMessage(message)).thenReturn(message);

        // Invoke
        ResponseEntity<Message> response = messageController.createMessage(message);

        // Analyze
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(message, response.getBody());
    }

    @Test
    public void testCreateMessageHandleException() throws IOException {
        // Setup
        Message message = new Message(1, "Message1", "Sugar",false);

        // When createMessage is called, throw an IOException
        doThrow(new IllegalArgumentException()).when(mockMessageFileDAO).createMessage(message);

        // Invoke
        ResponseEntity<Message> response = messageController.createMessage(message);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testCreateMessageUserDoesNotExist() throws IOException {
        // Setup
        Message message = new Message(1, "NonExistentUser", "Hello!",false);

        doThrow(new IOException()).when(mockMessageFileDAO).createMessage(message);

        // Invoke
        ResponseEntity<Message> response = messageController.createMessage(message);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testGetMessagesFrom() throws IOException {
        // Setup
        String username = "Sugar";
        Message[] messages = new Message[2];
        messages[0] = new Message(1, "Message1", "Sugar",false);
        messages[1] = new Message(1, "Message2", "Spice",false);

        // When getMessagesFrom is called return the messages created above
        when(mockMessageFileDAO.getMessagesFrom(username)).thenReturn(messages);

        // Invoke
        ResponseEntity<Message[]> response = messageController.getMessagesFrom(username);

        // Analyze 
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(messages, response.getBody());
    }

    @Test
    public void testGetMessagesFromHandleException() throws IOException {
        // Setup
        String username = "Sugar";
        // When getMessagesFrom is called, throw an IOException
        doThrow(new IllegalArgumentException()).when(mockMessageFileDAO).getMessagesFrom(username);

        // Invoke
        ResponseEntity<Message[]> response = messageController.getMessagesFrom(username);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}
