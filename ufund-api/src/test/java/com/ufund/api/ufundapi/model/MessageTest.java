package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * The unit test suite for the Message class
 * 
 * @author Kosmo Sarigiannis
 */
@Tag("Model-tier")
public class MessageTest {
    @Test
    public void testCtor() {
        // Setup
        int expected_id = 99;
        String expected_user = "Larry";
        String expected_content = "Would you look at that!";
        boolean expected_toUser = false;

        // Invoke
        Message message = new Message(expected_id,expected_user,expected_content,expected_toUser);

        // Analyze
        assertEquals(expected_id,message.getId());
        assertEquals(expected_user,message.getUser());
        assertEquals(expected_content,message.getContent());
        assertEquals(expected_toUser, message.getToUser());
    }

    @Test
    public void testToString() {
        int id = 99;
        String user = "Larry";
        String content = "Would you look at that!";

        String expected_string = String.format(Message.STRING_FORMAT,user,content);

        Message message = new Message(id,user,content,false);
   
        // Invoke
        String actual_string = message.toString();

        // Analyze
        assertEquals(expected_string, actual_string);
    }

    @Test
    public void testEquals() {
        // Setup
        int id1 = 99;
        int id2 = 100;
        Message message1 = new Message(id1, "Message1", "Butter",false);
        Message message2 = new Message(id1, "Message2", "Spice",true);
        Message message3 = new Message(id2, "Message3", "Everything Nice",false);

        // Analyze
        assertEquals(message1, message2); // Same id
        assertNotEquals(message1, message3); // Different id
        assertNotEquals(message2, message3); // Different id
    }

    @Test
    public void testHashCode() {
        // Setup
        int id1 = 99;
        int id2 = 100;
        Message message1 = new Message(id1, "Message1", "Butter",false);
        Message message2 = new Message(id1, "Message2", "Spice",false);
        Message message3 = new Message(id2, "Message3", "Everything Nice",true);

        // Analyze
        assertEquals(message1.hashCode(), message2.hashCode()); // Same id
        assertNotEquals(message1.hashCode(), message3.hashCode()); // Different id
        assertNotEquals(message2.hashCode(), message3.hashCode()); // Different id
    }

    @Test
    public void testGetToUser() {
        // Setup
        int id = 99;
        Message message = new Message(id, "Message1", "Butter",false);

        // Invoke
        boolean toUser = message.getToUser();

        // Analyze
        assertEquals(false, toUser);
    }
}
