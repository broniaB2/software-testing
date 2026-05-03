package edu.sc.bse3211.meetingplanner;

import java.util.Objects;

public class Room {
    private final String name;
    private final int capacity;

    public Room(String name, int capacity) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Room name must not be empty");
        }
        if (capacity < 1) {
            throw new IllegalArgumentException("Room capacity must be at least 1");
        }
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Room)) return false;
        Room room = (Room) o;
        return name.equals(room.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Room{name='" + name + "', capacity=" + capacity + "}";
    }
}
