package edu.sc.bse3211.meetingplanner;

import org.junit.Test;
import static org.junit.Assert.*;

public class RoomTest {

    @Test
    public void testCreateRoomValid() {
        Room room = new Room("Conference Room A", 10);
        assertEquals("Conference Room A", room.getName());
        assertEquals(10, room.getCapacity());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateRoomNullName() {
        new Room(null, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateRoomNegativeCapacity() {
        new Room("Room", -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateRoomZeroCapacity() {
        new Room("Room", 0);
    }

    @Test
    public void testRoomEquality() {
        Room room1 = new Room("Room A", 5);
        Room room2 = new Room("Room A", 10);
        Room room3 = new Room("Room B", 5);
        assertEquals(room1, room2);
        assertNotEquals(room1, room3);
    }
}
