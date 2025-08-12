package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Message;

@Tag("Persistence-tier")
public class MessageFileDAOTest {
    MessageFileDAO messageFileDAO;
    Message[] testMessages;
    ObjectMapper mockObjectMapper;
    UserFileDAO mockUserFileDAO;

    /**
     * Before each test, we will create and inject a Mock Object Mapper to
     * isolate the tests from the underlying file
     * @throws IOException
     */
    @BeforeEach
    public void setupMessageFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        mockUserFileDAO = mock(UserFileDAO.class);
        testMessages = new Message[3];
        testMessages[0] = new Message(99,"Sugar","Add Message List",false);
        testMessages[1] = new Message(100,"Butter","Edit Message List",true);
        testMessages[2] = new Message(101,"Lettuce","Delete Message List",false);

        // When the object mapper is supposed to read from the file
        // the mock object mapper will return the message array above
        when(mockObjectMapper
            .readValue(new File("test-messages.json"),Message[].class))
                .thenReturn(testMessages);
        messageFileDAO = new MessageFileDAO("test-messages.json",mockObjectMapper,mockUserFileDAO);
    }

    @Test
    public void testGetMessages() {
        // Invoke
        Message[] messages = messageFileDAO.getMessages();
        
        // Analyze
        assertEquals(messages.length,testMessages.length);
        for (int i = 0; i < testMessages.length;++i)
            assertEquals(messages[i],testMessages[i]);
    }

    @Test
    public void testConstructorException() throws IOException {
        // Setup
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);
        // We want to simulate with a Mock Object Mapper that an
        // exception was raised during JSON object deseerialization
        // into Java objects
        // When the Mock Object Mapper readValue method is called
        // from the MessageFileDAO load method, an IOException is
        // raised
        doThrow(new IOException())
            .when(mockObjectMapper)
                .readValue(new File("test-messages.json"),Message[].class);

        // Invoke & Analyze
        assertThrows(IOException.class,
                        () -> new MessageFileDAO("test-messages.json",mockObjectMapper,mockUserFileDAO),
                        "IOException not thrown");
    }

    @Test
    public void testCreateMessage() throws IOException {
        // Setup
        Message message = new Message(102,"Larry","blah blah blah",false);
        
        when(mockUserFileDAO.userExists("Larry")).thenReturn(true);

        // Invoke
        messageFileDAO.createMessage(message);

        // Analyze
        Message[] messages = messageFileDAO.getMessages();
        assertEquals(messages.length,testMessages.length+1);
        
    }

    @Test
    public void testCreateMessageUserNotFound() throws IOException {
        // Setup
        Message message = new Message(102,"Larry","blah blah blah",false);
        
        when(mockUserFileDAO.userExists("Larry")).thenReturn(false);

        // Invoke & Analyze
        assertThrows(IllegalArgumentException.class,
                        () -> messageFileDAO.createMessage(message),
                        "IllegalArgumentException not thrown");
    }

    @Test
    public void testGetMessageFrom() throws IOException {
        // Setup
        Message message = new Message(102,"Larry","blah blah blah",false);
        
        when(mockUserFileDAO.userExists("Larry")).thenReturn(true);
        messageFileDAO.createMessage(message);

        // Invoke
        Message[] retrievedMessage = messageFileDAO.getMessagesFrom("Larry");

        // Analyze
        assertEquals((Message)retrievedMessage[0],message);
    }

    @Test
    public void testGetMessageFromUserNotFound() throws IOException {

        when(mockUserFileDAO.userExists("Larry")).thenReturn(false);

        // Invoke & Analyze
        assertThrows(IllegalArgumentException.class, () -> messageFileDAO.getMessagesFrom("Larry"), "IllegalArgumentException not thrown");
    }
}
