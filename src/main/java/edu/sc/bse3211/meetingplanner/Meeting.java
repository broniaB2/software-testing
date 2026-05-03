package edu.sc.bse3211.meetingplanner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class Meeting {
    private final String title;
    private final Date start;
    private final Date end;
    private final Room room;
    private final Person organizer;
    private final List<Person> participants;

    public Meeting(String title, Date start, Date end, Room room, Person organizer, List<Person> participants) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title must not be empty");
        }
        if (start == null || end == null || !start.before(end)) {
            throw new IllegalArgumentException("Meeting must have a valid start and end time");
        }
        if (room == null) {
            throw new IllegalArgumentException("Meeting room is required");
        }
        if (organizer == null) {
            throw new IllegalArgumentException("Meeting organizer is required");
        }

        this.title = title;
        this.start = new Date(start.getTime());
        this.end = new Date(end.getTime());
        this.room = room;
        this.organizer = organizer;
        this.participants = participants == null ? new ArrayList<Person>() : new ArrayList<Person>(participants);
    }

    public String getTitle() {
        return title;
    }

    public Date getStart() {
        return new Date(start.getTime());
    }

    public Date getEnd() {
        return new Date(end.getTime());
    }

    public Room getRoom() {
        return room;
    }

    public Person getOrganizer() {
        return organizer;
    }

    public List<Person> getParticipants() {
        return Collections.unmodifiableList(participants);
    }

    public boolean conflictsWith(Meeting other) {
        if (other == null) {
            return false;
        }
        boolean sameRoom = room.equals(other.room);
        boolean overlaps = start.before(other.end) && end.after(other.start);
        return sameRoom && overlaps;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Meeting)) return false;
        Meeting meeting = (Meeting) o;
        return title.equals(meeting.title) && start.equals(meeting.start) && end.equals(meeting.end)
                && room.equals(meeting.room) && organizer.equals(meeting.organizer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, start, end, room, organizer);
    }
}
