package edu.sc.bse3211.meetingplanner;

import org.junit.Test;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import static org.junit.Assert.*;

public class MeetingTest {

    @Test
    public void testCreateMeetingValid() {
        Room room = new Room("Red", 8);
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Meeting meeting = new Meeting("Standup", start, end, room, alice, new ArrayList<Person>());
        assertEquals("Standup", meeting.getTitle());
        assertEquals(start, meeting.getStart());
        assertEquals(end, meeting.getEnd());
        assertEquals(room, meeting.getRoom());
        assertEquals(alice, meeting.getOrganizer());
        assertTrue(meeting.getParticipants().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateMeetingNullTitle() {
        Room room = new Room("Red", 8);
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        new Meeting(null, start, end, room, alice, new ArrayList<Person>());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateMeetingNullOrganizer() {
        Room room = new Room("Red", 8);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        new Meeting("Standup", start, end, room, null, new ArrayList<Person>());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateMeetingNullRoom() {
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        new Meeting("Standup", start, end, null, alice, new ArrayList<Person>());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateMeetingNullStart() {
        Room room = new Room("Red", 8);
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        new Meeting("Standup", null, end, room, alice, new ArrayList<Person>());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateMeetingNullEnd() {
        Room room = new Room("Red", 8);
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        new Meeting("Standup", start, null, room, alice, new ArrayList<Person>());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateMeetingStartAfterEnd() {
        Room room = new Room("Red", 8);
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        new Meeting("Standup", start, end, room, alice, new ArrayList<Person>());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNullParticipant() {
        Room room = new Room("Red", 8);
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Meeting meeting = new Meeting("Standup", start, end, room, alice, new ArrayList<Person>());
        meeting.addParticipant(null);
    }

    @Test
    public void testMeetingConflictsWithSameRoom() {
        Room room = new Room("Red", 8);
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);

        Date start1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date start2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 30).getTime();
        Date end2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 30).getTime();

        Meeting meeting1 = new Meeting("Standup", start1, end1, room, alice, new ArrayList<Person>());
        Meeting meeting2 = new Meeting("Review", start2, end2, room, alice, new ArrayList<Person>());

        assertTrue(meeting1.conflictsWith(meeting2));
    }

    @Test
    public void testMeetingDoesNotConflictDifferentRoom() {
        Room roomA = new Room("Red", 8);
        Room roomB = new Room("Blue", 10);
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);

        Date start1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date start2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 30).getTime();
        Date end2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 30).getTime();

        Meeting meeting1 = new Meeting("Standup", start1, end1, roomA, alice, new ArrayList<Person>());
        Meeting meeting2 = new Meeting("Review", start2, end2, roomB, alice, new ArrayList<Person>());

        assertFalse(meeting1.conflictsWith(meeting2));
    }

    @Test
    public void testMeetingDoesNotConflictAdjacentTimes() {
        Room room = new Room("Red", 8);
        Organization org = new Organization("Group");
        Person alice = new Person("Alice", "alice@example.com", org);

        Date start1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 9, 0).getTime();
        Date end1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date start2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 10, 0).getTime();
        Date end2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 2, 11, 0).getTime();

        Meeting meeting1 = new Meeting("Standup", start1, end1, room, alice, new ArrayList<Person>());
        Meeting meeting2 = new Meeting("Review", start2, end2, room, alice, new ArrayList<Person>());

        assertFalse(meeting1.conflictsWith(meeting2));
    }
}
