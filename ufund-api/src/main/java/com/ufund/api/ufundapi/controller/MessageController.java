package com.ufund.api.ufundapi.controller;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.model.Message;
import com.ufund.api.ufundapi.persistence.MessageFileDAO;

/**
 * Handles the REST API requests for the Messages resource
 * <p>
 * {@literal @}RestController Spring annotation identifies this class as a REST API
 * method handler to the Spring framework
 * 
 * @author Kosmo Sarigiannis
 * @author Toby Prescott
 */
@RestController
@RequestMapping("messages") 
public class MessageController {
    private static final Logger LOG = Logger.getLogger(MessageController.class.getName());
    private MessageFileDAO messageDao;

    /**
     * Creates a REST API controller to reponds to requests
     * 
     * @param messageDao The {@link MessageFileDAO Message Data Access Object} to perform CRUD operations
     * <br>
     * This dependency is injected by the Spring Framework
     */
    public MessageController(MessageFileDAO messageDao) {
        //this.userFileDAO = userFileDAO;
        this.messageDao = messageDao;
    }

    /**
     * Responds to the GET request for all {@linkplain Message messages}
     * 
     * @return ResponseEntity with array of {@link Message messages} objects (may be empty) and
     * HTTP status of OK<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("")
    public ResponseEntity<Message[]> getMessages() {
        LOG.info("GET /messages");

        try {
            Message[] messages = messageDao.getMessages();
            return new ResponseEntity<>(messages, HttpStatus.OK);
        } catch(Exception e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Responds to the GET request for all {@linkplain Message messages} from a specific user
     * 
     * @param username The username of the user to get messages from
     * 
     * @return ResponseEntity with array of {@link Message messages} objects (may be empty) and
     * HTTP status of OK<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("/{username}")
    public ResponseEntity<Message[]> getMessagesFrom(@PathVariable String username) {
        LOG.info("GET /messages/{username}");

        try {
            Message[] messages = messageDao.getMessagesFrom(username);
            return new ResponseEntity<>(messages, HttpStatus.OK);
        } catch(Exception e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }

    

    /**
     * Responds to the POST request to add a {@linkplain Message message}
     * 
     * @param message The {@link Message message} to add
     * 
     * @return ResponseEntity with {@link Message message} object and HTTP status of CREATED<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @PostMapping("")
    public ResponseEntity<Message> createMessage(@RequestBody Message message) {
        LOG.info("POST /messages" + message);
        try {
            messageDao.createMessage(message);
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } catch(Exception e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
