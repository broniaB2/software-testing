package edu.sc.bse3211.meetingplanner;

public class TimeConflictException extends Exception {
    public TimeConflictException(String message) {
        super(message);
    }

    public TimeConflictException(String message, Throwable cause) {
        super(message, cause);
    }
}
