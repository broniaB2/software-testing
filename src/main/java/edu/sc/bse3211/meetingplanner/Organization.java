package edu.sc.bse3211.meetingplanner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Organization {
    private final String name;
    private final List<Person> members = new ArrayList<Person>();

    public Organization(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Organization name must not be empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addMember(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("Person must not be null");
        }
        if (!members.contains(person)) {
            members.add(person);
        }
    }

    public List<Person> getMembers() {
        return Collections.unmodifiableList(members);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Organization)) return false;
        Organization that = (Organization) o;
        return name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
