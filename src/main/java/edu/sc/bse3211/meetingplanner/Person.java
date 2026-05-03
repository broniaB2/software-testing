package edu.sc.bse3211.meetingplanner;

import java.util.Objects;

public class Person {
    private final String name;
    private final String email;
    private final Organization organization;

    public Person(String name, String email, Organization organization) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Person name must not be empty");
        }
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Person email must not be empty");
        }
        this.name = name;
        this.email = email;
        this.organization = organization;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Organization getOrganization() {
        return organization;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return email.equals(person.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', email='" + email + "'}";
    }
}
