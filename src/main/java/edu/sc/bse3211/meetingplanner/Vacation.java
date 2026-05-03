package edu.sc.bse3211.meetingplanner;

import java.util.Date;
import java.util.Objects;

public class Vacation {
    private final Person person;
    private final Date start;
    private final Date end;

    public Vacation(Person person, Date start, Date end) {
        if (person == null) {
            throw new IllegalArgumentException("Person must not be null");
        }
        if (start == null || end == null || !start.before(end)) {
            throw new IllegalArgumentException("Vacation must have valid start and end");
        }
        this.person = person;
        this.start = new Date(start.getTime());
        this.end = new Date(end.getTime());
    }

    public Person getPerson() {
        return person;
    }

    public Date getStart() {
        return new Date(start.getTime());
    }

    public Date getEnd() {
        return new Date(end.getTime());
    }

    public boolean conflictsWith(Vacation other) {
        if (other == null || !person.equals(other.person)) {
            return false;
        }
        return start.before(other.end) && end.after(other.start);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vacation)) return false;
        Vacation vacation = (Vacation) o;
        return person.equals(vacation.person) && start.equals(vacation.start) && end.equals(vacation.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(person, start, end);
    }
}