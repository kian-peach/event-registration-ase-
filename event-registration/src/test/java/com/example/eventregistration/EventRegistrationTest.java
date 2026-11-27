package com.example.eventregistration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EventRegistrationTest {
  @Test
  void registersAttendeesAndRejectsDuplicates() {
    EventRegistration registration = new EventRegistration();

    assertTrue(registration.registerAttendee("Alex"));
    assertFalse(registration.registerAttendee("Alex"));
    assertEquals(1, registration.getAttendeeCount());
  }
}
