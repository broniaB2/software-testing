package edu.sc.bse3211.meetingplanner;

import org.junit.Test;
import static org.junit.Assert.*;

public class OrganizationTest {

    @Test
    public void testCreateOrganizationValid() {
        Organization org = new Organization("TechCo");
        assertEquals("TechCo", org.getName());
        assertTrue(org.getMembers().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateOrganizationNullName() {
        new Organization(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateOrganizationEmptyName() {
        new Organization("");
    }

    @Test
    public void testAddMemberValid() {
        Organization org = new Organization("TechCo");
        Person bob = new Person("Bob", "bob@example.com", org);
        org.addMember(bob);
        assertEquals(1, org.getMembers().size());
        assertTrue(org.getMembers().contains(bob));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNullMember() {
        Organization org = new Organization("TechCo");
        org.addMember(null);
    }

    @Test
    public void testRemoveMemberValid() {
        Organization org = new Organization("TechCo");
        Person bob = new Person("Bob", "bob@example.com", org);
        org.addMember(bob);
        org.removeMember(bob);
        assertTrue(org.getMembers().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRemoveNullMember() {
        Organization org = new Organization("TechCo");
        org.removeMember(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRemoveNonMember() {
        Organization org = new Organization("TechCo");
        Person bob = new Person("Bob", "bob@example.com", org);
        Person alice = new Person("Alice", "alice@example.com", org);
        org.addMember(bob);
        org.removeMember(alice);
    }
}
