package com.ufund.api.ufundapi.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Message {
    static final String STRING_FORMAT = "Message [user=%s,content=%s]";

    @JsonProperty("id")
     private int id;
    @JsonProperty("user") 
     private String user;
    @JsonProperty("content") 
     private String content;
    @JsonProperty("toUser")
     private boolean toUser;

    /**
     * Create a need with the given id, name, priority, and cost
     * 
     * @param id The id of the need
     * @param user The helper username associated with the message
     * @param content The actual message text.
     * 
     * {@literal @}JsonProperty is used in serialization and deserialization
     * of the JSON object to the Java object in mapping the fields.  If a field
     * is not provided in the JSON object, the Java field gets the default Java
     * value, i.e. 0 for int
     */
    public Message(@JsonProperty(value = "id") int id, 
                @JsonProperty(value = "user",required = true) String user, 
                @JsonProperty(value = "content",required = true) String content,
                @JsonProperty(value = "toUser", required = true) boolean toUser) {
        this.id = id;
        this.user = user;
        this.content = content;
        this.toUser = toUser;
    }

    /**
     * Retrieves the id of the need
     * 
     * @return The id of the need
     */
    public int getId() {return id;}

    /**
     * Retrieves the username accociated with this message
     * 
     * @return This message's user
     */
    public String getUser() {return user;}

    /**
     * Retrieves the message text of this message
     * 
     * @return The content of the need
     */
    public String getContent() {return content;}

    /**
     * Retrieves the boolean value of toUser
     * 
     * @return The boolean value of toUser
     */
    public boolean getToUser() {return toUser;}

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT,user,content);
    }

    @Override
    public boolean equals(Object o) {
        Message message = (Message) o;
        if(message.getToUser() == this.getToUser() && message.getUser().equals(this.getUser()) && message.getContent().equals(this.getContent())) {
            return true;
        }
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id == message.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
