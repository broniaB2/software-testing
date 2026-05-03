package edu.sc.bse3211.meetingplanner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Calendar implements PlannerInterface {
    private final List<Room> rooms = new ArrayList<Room>();
    private final List<Meeting> meetings = new ArrayList<Meeting>();
    private final List<Vacation> vacations = new ArrayList<Vacation>();

    public void addRoom(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Room must not be null");
        }
        if (!rooms.contains(room)) {
            rooms.add(room);
        }
    }

    public List<Room> getRooms() {
        return Collections.unmodifiableList(rooms);
    }

    public void scheduleMeeting(Meeting meeting) throws TimeConflictException {
        if (meeting == null) {
            throw new IllegalArgumentException("Meeting must not be null");
        }
        if (meeting.getRoom() == null) {
            throw new IllegalArgumentException("Meeting room is required");
        }
        if (!rooms.contains(meeting.getRoom())) {
            throw new IllegalArgumentException("Room is not registered in the calendar");
        }
        if (!meeting.getStart().before(meeting.getEnd())) {
            throw new IllegalArgumentException("Meeting start must be before end");
        }
        for (Meeting existing : meetings) {
            if (existing.conflictsWith(meeting)) {
                throw new TimeConflictException("Meeting conflicts with existing meeting: " + existing.getTitle());
            }
        }
        meetings.add(meeting);
    }

    public void cancelMeeting(Meeting meeting) {
        meetings.remove(meeting);
    }

    public void bookVacation(Person person, Date start, Date end) throws TimeConflictException {
        if (person == null) {
            throw new IllegalArgumentException("Person must not be null");
        }
        if (start == null || end == null || !start.before(end)) {
            throw new IllegalArgumentException("Vacation must have valid start and end");
        }
        Vacation vacation = new Vacation(person, start, end);
        for (Vacation existing : vacations) {
            if (existing.conflictsWith(vacation)) {
                throw new TimeConflictException("Vacation conflicts with existing vacation for " + person.getName());
            }
        }
        vacations.add(vacation);
    }

    public List<Meeting> getMeetings() {
        return Collections.unmodifiableList(meetings);
    }

    public List<Room> getAvailableRooms(Date start, Date end) {
        if (start == null || end == null || !start.before(end)) {
            throw new IllegalArgumentException("Start and end must be valid and start before end");
        }
        List<Room> available = new ArrayList<Room>(rooms);
        for (Meeting meeting : meetings) {
            if (meeting.getStart().before(end) && meeting.getEnd().after(start)) {
                available.remove(meeting.getRoom());
            }
        }
        return Collections.unmodifiableList(available);
    }

    public List<Person> getAvailablePersons(Date start, Date end) {
        if (start == null || end == null || !start.before(end)) {
            throw new IllegalArgumentException("Start and end must be valid and start before end");
        }
        List<Person> allPersons = new ArrayList<Person>();
        for (Meeting meeting : meetings) {
            if (!allPersons.contains(meeting.getOrganizer())) {
                allPersons.add(meeting.getOrganizer());
            }
            for (Person participant : meeting.getParticipants()) {
                if (!allPersons.contains(participant)) {
                    allPersons.add(participant);
                }
            }
        }
        for (Vacation vacation : vacations) {
            if (!allPersons.contains(vacation.getPerson())) {
                allPersons.add(vacation.getPerson());
            }
        }
        List<Person> available = new ArrayList<Person>(allPersons);
        for (Meeting meeting : meetings) {
            if (meeting.getStart().before(end) && meeting.getEnd().after(start)) {
                available.remove(meeting.getOrganizer());
                available.removeAll(meeting.getParticipants());
            }
        }
        for (Vacation vacation : vacations) {
            if (vacation.getStart().before(end) && vacation.getEnd().after(start)) {
                available.remove(vacation.getPerson());
            }
        }
        return Collections.unmodifiableList(available);
    }

    public String printRoomAgenda(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Room must not be null");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Agenda for room: ").append(room.getName()).append("\n");
        for (Meeting meeting : meetings) {
            if (meeting.getRoom().equals(room)) {
                sb.append(meeting.getTitle()).append(" - ")
                  .append(meeting.getStart()).append(" to ").append(meeting.getEnd())
                  .append(" (Organizer: ").append(meeting.getOrganizer().getName()).append(")\n");
            }
        }
        return sb.toString();
    }

    public String printPersonAgenda(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("Person must not be null");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Agenda for person: ").append(person.getName()).append("\n");
        for (Meeting meeting : meetings) {
            if (meeting.getOrganizer().equals(person) || meeting.getParticipants().contains(person)) {
                sb.append(meeting.getTitle()).append(" - ")
                  .append(meeting.getStart()).append(" to ").append(meeting.getEnd())
                  .append(" in ").append(meeting.getRoom().getName()).append("\n");
            }
        }
        for (Vacation vacation : vacations) {
            if (vacation.getPerson().equals(person)) {
                sb.append("Vacation - ")
                  .append(vacation.getStart()).append(" to ").append(vacation.getEnd()).append("\n");
            }
        }
        return sb.toString();
    }
}
