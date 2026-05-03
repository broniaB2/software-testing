package edu.sc.bse3211.meetingplanner;

import java.util.Date;
import java.util.List;

public interface PlannerInterface {
    void addRoom(Room room);

    void scheduleMeeting(Meeting meeting) throws TimeConflictException;

    void cancelMeeting(Meeting meeting);

    void bookVacation(Person person, Date start, Date end) throws TimeConflictException;

    List<Meeting> getMeetings();

    List<Room> getAvailableRooms(Date start, Date end);

    List<Person> getAvailablePersons(Date start, Date end);

    String printRoomAgenda(Room room);

    String printPersonAgenda(Person person);
}
