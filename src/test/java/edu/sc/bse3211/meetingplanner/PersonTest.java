package edu.sc.bse3211.meetingplanner;

import org.junit.Test;
import static org.junit.Assert.*;

public class PersonTest {

    @Test
    public void testCreatePersonValid() {
        Organization org = new Organization("Acme");
        Person person = new Person("Alice", "alice@example.com", org);
        assertEquals("Alice", person.getName());
        assertEquals("alice@example.com", person.getEmail());
        assertEquals(org, person.getOrganization());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreatePersonNullName() {
        Organization org = new Organization("Acme");
        new Person(null, "email", org);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreatePersonEmptyName() {
        Organization org = new Organization("Acme");
        new Person("", "email", org);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreatePersonNullOrganization() {
        new Person("Alice", "email", null);
    }

    @Test
    public void testPersonEquality() {
        Organization org = new Organization("Acme");
        Person person1 = new Person("Alice", "alice1@example.com", org);
        Person person2 = new Person("Alice", "alice2@example.com", org);
        Person person3 = new Person("Bob", "bob@example.com", org);
        assertEquals(person1, person2);
        assertNotEquals(person1, person3);
    }
}
