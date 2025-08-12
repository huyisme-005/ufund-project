package com.ufund.api.ufundapi.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;


/**
 * Represents a Need entity
 * 
 * @author Kosmo Sarigiannis
 * @author Huy Le (hl9082)
 * @author Toby Prescott
 */
public class Need {

    static final String STRING_FORMAT = "Need [name=%s,priority=%d,cost=%d,quantity=%d,isFulfilled=%b]";

    @JsonProperty("id")
     private int id;
    @JsonProperty("name") 
    private String name;
    @JsonProperty("priority") 
    private int priority;
    @JsonProperty("cost") 
    private int cost;
    @JsonProperty("quantity")
    private int quantity;
    @JsonProperty("isFulfilled")
    private boolean isFulfilled;

    /**
     * Create a need with the given id, name, priority, and cost
     * 
     * @param id The id of the need
     * @param name The name of the need
     * @param priority The priority of the need
     * @param cost The cost of the need
     * @param quantity The quantity of the need
     * @param isFulfilled Whether the need is fulfilled
     *
     * 
     * {@literal @}JsonProperty is used in serialization and deserialization
     * of the JSON object to the Java object in mapping the fields.  If a field
     * is not provided in the JSON object, the Java field gets the default Java
     * value, i.e. 0 for int
     */
    public Need(@JsonProperty(value = "id") int id, 
                @JsonProperty(value = "name",required = true) String name, 
                @JsonProperty(value = "priority",required = true) int priority, 
                @JsonProperty(value = "cost",required = true) int cost,
                @JsonProperty(value = "quantity",required = true) int quantity,
                @JsonProperty(value = "isFulfilled") boolean isFulfilled) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.cost = cost;
        this.quantity = quantity;
        this.isFulfilled = isFulfilled;
    }

    /**
     * Retrieves the id of the need
     * 
     * @return The id of the need
     */
    public int getId() {return id;}

    /**
     * Retrieves the name of the need
     * 
     * @return The name of the need
     */
    public String getName() {return name;}

    /**
     * Retrieves the priority of the need
     * 
     * @return The priority of the need
     */
    public int getPriority() {return priority;}

    /**
     * Retrieves the cost of the need
     * 
     * @return The cost of the need
     */
    public int getCost() {return cost;}

    /**
     * Retrieves whether the need is fulfilled
     * 
     * @return Whether the need is fulfilled
     */
    @JsonIgnore
    public boolean isFulfilled() {return isFulfilled;}

    /**
     * Changes the id of the need
     */
    public void setFulfilled(boolean isFulfilled) {
        this.isFulfilled = isFulfilled;
    }

    /**
     * Retrieves the quantity of the need
     * 
     * @return The quantity of the need
     */
    public int getQuantity() {
        if(quantity == 0){
            setFulfilled(true);
        }
        return quantity;
    }

    /**
     * Changes the quantity of the need
     * 
     * @param quantity The new quantity of the need
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void decrementQuantity(int amount) {
        this.quantity-=amount;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT,name,priority,cost,quantity,isFulfilled);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Need need = (Need) o;
        return id == need.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public void setName(String name) {
        this.name = name;
    }
}
