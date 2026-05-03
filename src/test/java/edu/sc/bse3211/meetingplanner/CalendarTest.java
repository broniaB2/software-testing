package edu.sc.bse3211.meetingplanner;

import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import static org.junit.Assert.*;

public class CalendarTest {
    private Calendar calendar;
    private Room room;
    private Person alice;
    private Organization org;

    @Before
    public void setUp() {
        calendar = new Calendar();
        room = new Room("Oak", 12);
        org = new Organization("TestOrg");
        alice = new Person("Alice", "alice@example.com", org);
        calendar.addRoom(room);
    }

    @Test
    public void testAddRoomValid() {
        Room newRoom = new Room("Maple", 8);
        calendar.addRoom(newRoom);
        assertTrue(calendar.getRooms().contains(newRoom));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNullRoom() {
        calendar.addRoom(null);
    }

    @Test
    public void testScheduleMeetingValid() throws TimeConflictException {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Meeting meeting = new Meeting("Planning", start, end, room, alice, new ArrayList<Person>());
        calendar.scheduleMeeting(meeting);
        assertEquals(1, calendar.getMeetings().size());
        assertTrue(calendar.getMeetings().contains(meeting));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testScheduleNullMeeting() throws TimeConflictException {
        calendar.scheduleMeeting(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testScheduleMeetingUnregisteredRoom() throws TimeConflictException {
        Room unregistered = new Room("Unregistered", 5);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Meeting meeting = new Meeting("Planning", start, end, unregistered, alice, new ArrayList<Person>());
        calendar.scheduleMeeting(meeting);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testScheduleMeetingInvalidDates() throws TimeConflictException {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Meeting meeting = new Meeting("Planning", start, end, room, alice, new ArrayList<Person>());
        calendar.scheduleMeeting(meeting);
    }

    @Test(expected = TimeConflictException.class)
    public void testScheduleConflictingMeetingThrows() throws TimeConflictException {
        Date start1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Date start2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 30).getTime();
        Date end2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 30).getTime();
        Meeting first = new Meeting("Planning", start1, end1, room, alice, new ArrayList<Person>());
        Meeting conflict = new Meeting("Review", start2, end2, room, alice, new ArrayList<Person>());
        calendar.scheduleMeeting(first);
        calendar.scheduleMeeting(conflict);
    }

    @Test
    public void testCancelMeeting() throws TimeConflictException {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Meeting meeting = new Meeting("Planning", start, end, room, alice, new ArrayList<Person>());
        calendar.scheduleMeeting(meeting);
        calendar.cancelMeeting(meeting);
        assertTrue(calendar.getMeetings().isEmpty());
    }

    @Test
    public void testCancelNullMeeting() {
        calendar.cancelMeeting(null); // Should not throw
    }

    @Test
    public void testBookVacationValid() throws TimeConflictException {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        calendar.bookVacation(alice, start, end);
        // No direct getter for vacations, but getAvailablePersons should reflect it
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBookVacationNullPerson() throws TimeConflictException {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        calendar.bookVacation(null, start, end);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBookVacationInvalidDates() throws TimeConflictException {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        calendar.bookVacation(alice, start, end);
    }

    @Test(expected = TimeConflictException.class)
    public void testBookConflictingVacation() throws TimeConflictException {
        Date start1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Date start2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 30).getTime();
        Date end2 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 30).getTime();
        calendar.bookVacation(alice, start1, end1);
        calendar.bookVacation(alice, start2, end2);
    }

    @Test
    public void testGetAvailableRooms() throws TimeConflictException {
        Room secondRoom = new Room("Maple", 8);
        calendar.addRoom(secondRoom);
        Date start1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end1 = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Meeting first = new Meeting("Planning", start1, end1, room, alice, new ArrayList<Person>());
        calendar.scheduleMeeting(first);
        Date checkStart = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 15).getTime();
        Date checkEnd = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 45).getTime();
        assertEquals(1, calendar.getAvailableRooms(checkStart, checkEnd).size());
        assertTrue(calendar.getAvailableRooms(checkStart, checkEnd).contains(secondRoom));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetAvailableRoomsInvalidDates() {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        calendar.getAvailableRooms(start, end);
    }

    @Test
    public void testGetAvailablePersons() throws TimeConflictException {
        Person bob = new Person("Bob", "bob@example.com", org);
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Meeting meeting = new Meeting("Planning", start, end, room, alice, new ArrayList<Person>());
        meeting.addParticipant(bob);
        calendar.scheduleMeeting(meeting);
        Date checkStart = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 15).getTime();
        Date checkEnd = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 45).getTime();
        assertTrue(calendar.getAvailablePersons(checkStart, checkEnd).isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetAvailablePersonsInvalidDates() {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        calendar.getAvailablePersons(start, end);
    }

    @Test
    public void testPrintRoomAgenda() throws TimeConflictException {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Meeting meeting = new Meeting("Planning", start, end, room, alice, new ArrayList<Person>());
        calendar.scheduleMeeting(meeting);
        String agenda = calendar.printRoomAgenda(room);
        assertTrue(agenda.contains("Agenda for room: Oak"));
        assertTrue(agenda.contains("Planning"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPrintRoomAgendaNullRoom() {
        calendar.printRoomAgenda(null);
    }

    @Test
    public void testPrintPersonAgenda() throws TimeConflictException {
        Date start = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 10, 0).getTime();
        Date end = new GregorianCalendar(2026, GregorianCalendar.MAY, 4, 11, 0).getTime();
        Meeting meeting = new Meeting("Planning", start, end, room, alice, new ArrayList<Person>());
        calendar.scheduleMeeting(meeting);
        String agenda = calendar.printPersonAgenda(alice);
        assertTrue(agenda.contains("Agenda for person: Alice"));
        assertTrue(agenda.contains("Planning"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPrintPersonAgendaNullPerson() {
        calendar.printPersonAgenda(null);
    }
}
