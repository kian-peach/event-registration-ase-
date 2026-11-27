package com.example.eventregistration;

import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

public final class EventRegistration {
  private final Set<String> attendees = new HashSet<>();

  public boolean registerAttendee(String attendeeName) {
    if (attendeeName == null || attendeeName.isBlank()) {
      throw new IllegalArgumentException("Attendee name must not be blank");
    }
    return attendees.add(attendeeName);
  }

  public int getAttendeeCount() {
    return attendees.size();
  }
}
