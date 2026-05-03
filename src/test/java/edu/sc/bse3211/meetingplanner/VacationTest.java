package edu.sc.bse3211.meetingplanner;

import org.junit.Test;
import java.util.Date;
import java.util.GregorianCalendar;
import static org.junit.Assert.*;

public class VacationTest {

    @Test
    public void testCreateVacationValid() {
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Vacation vacation = new Vacation(alice, start, end);
        assertEquals(alice, vacation.getPerson());
        assertEquals(start, vacation.getStart());
        assertEquals(end, vacation.getEnd());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateVacationNullPerson() {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        new Vacation(null, start, end);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateVacationNullStart() {
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        new Vacation(alice, null, end);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateVacationNullEnd() {
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        new Vacation(alice, start, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateVacationStartAfterEnd() {
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        new Vacation(alice, start, end);
    }

    @Test
    public void testVacationConflictsWithSamePerson() {
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date start2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 30).getTime();
        Date end2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 30).getTime();
        Vacation vacation1 = new Vacation(alice, start1, end1);
        Vacation vacation2 = new Vacation(alice, start2, end2);
        assertTrue(vacation1.conflictsWith(vacation2));
    }

    @Test
    public void testVacationDoesNotConflictDifferentPerson() {
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Person bob = new Person("Bob", "bob@example.com", org);
        Date start1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date start2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 30).getTime();
        Date end2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 30).getTime();
        Vacation vacation1 = new Vacation(alice, start1, end1);
        Vacation vacation2 = new Vacation(bob, start2, end2);
        assertFalse(vacation1.conflictsWith(vacation2));
    }

    @Test
    public void testVacationDoesNotConflictAdjacentTimes() {
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date start2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date end2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 11, 0).getTime();
        Vacation vacation1 = new Vacation(alice, start1, end1);
        Vacation vacation2 = new Vacation(alice, start2, end2);
        assertFalse(vacation1.conflictsWith(vacation2));
    }
}