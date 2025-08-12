package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Message;

/**
 * Implements the functionality for JSON file-based peristance for the Messages
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of this
 * class and injects the instance into other classes as messageed
 * 
 * @author Kosmo Sarigiannis
 * @author Toby Prescott
 */
@Component
public class MessageFileDAO {
    private static final Logger LOG = Logger.getLogger(MessageFileDAO.class.getName());

    /**
     * This is where we get the LOG.
     * 
     * @return LOG.
     */
    public static Logger getLOG() {
        return LOG;
    }

    private Map<Integer,Message> messages;   // Provides a local cache of the message objects
                                // so that we don't message to read from the file
                                // each time
    private ObjectMapper objectMapper;  // Provides conversion between Message
                                        // objects and JSON text format written
                                        // to the file
    private static int nextId;  // The next Id to assign to a new message
    private String filename;    // Filename to read from and write to
    private UserFileDAO userFileDAO; 
    

    /**
     * Creates a Message File Data Access Object
     * 
     * @param filename Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization and deserialization
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    public MessageFileDAO(@Value("${messages.file}") String filename,ObjectMapper objectMapper,UserFileDAO userFileDAO) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        this.userFileDAO = userFileDAO;
        load();  // load the messages from the file
    }

    /**
     * Generates the next id for a new {@linkplain Message message}
     * 
     * @return The next id
     */
    private synchronized static int nextId() {
        int id = nextId;
        ++nextId;
        return id;
    }
    
    /**
     * Loads {@linkplain Message messages} from the JSON file into the map
     * <br>
     * Also sets next id to one more than the greatest id found in the file
     * 
     * @return true if the file was read successfully
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        messages = new TreeMap<>();

        // Deserializes the JSON objects from the file into an array of messages
        // readValue will throw an IOException if there's an issue with the file
        // or reading from the file
        Message[] messageArray = objectMapper.readValue(new File(filename),Message[].class);

        // Add each message to the tree map and keep track of the greatest id
        for (Message message : messageArray) {
            messages.put(message.getId(),message);
            if (message.getId() > nextId)
                nextId = message.getId();
        }
        // Make the next id one greater than the maximum from the file
        nextId();
        return true;
    }

    /**
     * Saves the {@linkplain Message messages} from the map into the file as an array of JSON objects
     * 
     * @return true if the {@link Message messages} were written successfully
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        Message[] messageArray = getMessages();

        // Serializes the Java Objects to JSON objects into the file
        // writeValue will thrown an IOException if there is an issue
        // with the file or reading from the file
        objectMapper.writeValue(new File(filename),messageArray);
        return true;
    }

/**
     * Generates an array of {@linkplain Message messages} from the tree map for any
     * {@linkplain Message messages} that contains the text specified by containsText
     * <br>
     * If containsText is null, the array contains all of the {@linkplain Message messages}
     * in the tree map
     * 
     * @return  The array of {@link Message messages}, may be empty
     */
    private Message[] getMessagesArray() { // if containsText == null, no filter
        ArrayList<Message> messageArrayList = new ArrayList<>();

        for (Message message : messages.values()) {
            messageArrayList.add(message);
        }

        Message[] messageArray = new Message[messageArrayList.size()];
        messageArrayList.toArray(messageArray);
        return messageArray;
    }

    public Message[] getMessages() {
        synchronized(messages) {
            return getMessagesArray();
        }
    }

    /**
     * Creates and saves a {@linkplain Message message}
     * 
     * @param message {@linkplain Message message} object to be created and saved
     * @param userFileDAO {@linkplain UserFileDAO User Data Access Object} to check if the user exists
     * 
     * The id of the Message object is ignored and a new uniqe id is assigned
     *
     * @return new {@link Message message} if successful, false otherwise 
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Message createMessage(Message message) throws IOException {
        synchronized (messages) {
            // Check if the user exists
            LOG.info("Checking if user exists: " + message.getUser());
            if (!userFileDAO.userExists(message.getUser())) {
                throw new IllegalArgumentException("User does not exist: " + message.getUser());
            }else{
                // Create and save the message
                Message newMessage = new Message(nextId(), message.getUser(), message.getContent(),message.getToUser());
                messages.put(newMessage.getId(), newMessage);
                save();
                return newMessage;
            }
        }
    }

    /**
     * Retrieves all messages related to a specific user.
     * 
     * @param username The username to filter messages by.
     * @return An array of {@link Message} objects related to the user.
     */
public Message[] getMessagesFrom(String username) {
    synchronized (messages) {
        // Check if the user exists
        if (!userFileDAO.userExists(username)) {
            throw new IllegalArgumentException("User does not exist: " + username);
        }
        ArrayList<Message> userMessages = new ArrayList<>();
        for (Message message : messages.values()) {
            if (message.getUser().equals(username)) {
                userMessages.add(message);
            }
        }
        return userMessages.toArray(new Message[0]);
    }
}

    /**
     * @brief sets the object mapper.
     * 
     * @param objectMapper the object mapper.
     */
    public void setObjectMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * @brief sets the filename.
     * 
     * @param filename the name of the file.
     */
    public void setFilename(String filename) {
        this.filename = filename;
    }
}
