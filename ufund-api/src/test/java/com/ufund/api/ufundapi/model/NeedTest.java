package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * The unit test suite for the Need class
 * 
 * @author Toby Prescott
 * @author Huy Le (hl9082)
 */
@Tag("Model-tier")
public class NeedTest {
    @Test
    public void testCtor() {
        // Setup
        int expected_id = 99;
        String expected_name = "Delete Needs List";
        int expected_priority=1;
        int expected_cost=0;
        int expected_quantity=10;

        // Invoke
        Need need = new Need(expected_id,expected_name,expected_priority,expected_cost,expected_quantity,false);

        // Analyze
        assertEquals(expected_id,need.getId());
        assertEquals(expected_name,need.getName());
        assertEquals(expected_priority,need.getPriority());
        assertEquals(expected_cost,need.getCost());
        assertEquals(false, need.isFulfilled());
    }

    @Test
    public void testName() {
        // Setup
        int id = 99;
        String name = "Delete Needs List";
        int priority=1;
        int cost=0;
        int quantity=10;
        Need need = new Need(id,name,priority,cost,quantity,false);

        String expected_name = "View Needs";

        // Invoke
        need.setName(expected_name);

        // Analyze
        assertEquals(expected_name,need.getName());
    }

    @Test
    public void testToString() {
        // Setup
        int id = 99;
        String name = "Delete Needs List";
        int priority=1;
        int cost=0;
        int quantity=10;
        boolean isFulfilled = false;
        String expected_string = String.format(Need.STRING_FORMAT,name,priority,cost,quantity,isFulfilled);
        Need need = new Need(id,name,priority,cost,quantity,false);

        // Invoke
        String actual_string = need.toString();

        // Analyze
        assertEquals(expected_string, actual_string);
    }

    @Test
    public void testEquals() {
        // Setup
        int id1 = 99;
        int id2 = 100;
        Need need1 = new Need(id1, "Need1", 1, 100, 50,false);
        Need need2 = new Need(id1, "Need2", 2, 200,50, true);
        Need need3 = new Need(id2, "Need3", 3, 300, 50,false);

        // Analyze
        assertEquals(need1, need2); // Same id
        assertNotEquals(need1, need3); // Different id
        assertNotEquals(need2, need3); // Different id
    }

    @Test
    public void testHashCode() {
        // Setup
        int id1 = 99;
        int id2 = 100;
        Need need1 = new Need(id1, "Need1", 1, 100,50, false);
        Need need2 = new Need(id1, "Need2", 2, 200,50, true);
        Need need3 = new Need(id2, "Need3", 3, 300,50, false);

        // Analyze
        assertEquals(need1.hashCode(), need2.hashCode()); // Same id
        assertNotEquals(need1.hashCode(), need3.hashCode()); // Different id
        assertNotEquals(need2.hashCode(), need3.hashCode()); // Different id
    }

    @Test
    public void testSetFulfilled() {
        // Setup
        int id = 99;
        Need need = new Need(id, "Need1", 1, 100, 10, false);

        // Invoke
        need.setFulfilled(true);

        // Analyze
        assertEquals(true, need.isFulfilled());
    }

    @Test
    public void testSetQuantity() {
        // Setup
        int id = 99;
        Need need = new Need(id, "Need1", 1, 100, 10, false);
        int expected_quantity = 20;

        // Invoke
        need.setQuantity(expected_quantity);

        // Analyze
        assertEquals(expected_quantity, need.getQuantity());
    }

    @Test
    public void testDecrementQuantity() {
        // Setup
        int id = 99;
        Need need = new Need(id, "Need1", 1, 100, 10, false);
        int amount = 5;
        int expected_quantity = 5;

        // Invoke
        need.decrementQuantity(amount);

        // Analyze
        assertEquals(expected_quantity, need.getQuantity());
    }
}
