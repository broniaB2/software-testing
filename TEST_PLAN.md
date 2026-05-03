# Informal Test Plan for Meeting Planner System

## Overview
This test plan outlines the unit tests for the Meeting Planner system, covering the classes: Room, Person, Organization, Meeting, Calendar, and Vacation. The tests ensure normal functionality and handle illegal inputs/actions appropriately.

## Test Categories

### 1. Room Class Tests
- **Normal Execution:**
  - Create room with valid name and capacity
  - Verify getters return correct values
  - Test equality based on name

- **Illegal Inputs:**
  - Null name throws IllegalArgumentException
  - Negative capacity throws IllegalArgumentException
  - Zero capacity throws IllegalArgumentException

### 2. Person Class Tests
- **Normal Execution:**
  - Create person with valid name and organization
  - Verify getters return correct values
  - Test equality based on name

- **Illegal Inputs:**
  - Null name throws IllegalArgumentException
  - Null organization throws IllegalArgumentException

### 3. Organization Class Tests
- **Normal Execution:**
  - Create organization with valid name
  - Add members successfully
  - Remove members successfully
  - Get members list

- **Illegal Inputs:**
  - Null name throws IllegalArgumentException
  - Add null member throws IllegalArgumentException
  - Remove null member throws IllegalArgumentException
  - Remove non-member throws IllegalArgumentException

### 4. Meeting Class Tests
- **Normal Execution:**
  - Create meeting with valid parameters
  - Add participants successfully
  - Check for conflicts between meetings
  - Verify getters return correct values

- **Illegal Inputs:**
  - Null title throws IllegalArgumentException
  - Null organizer throws IllegalArgumentException
  - Null room throws IllegalArgumentException
  - Null start/end dates throw IllegalArgumentException
  - Start date after end date throws IllegalArgumentException
  - Add null participant throws IllegalArgumentException

### 5. Vacation Class Tests
- **Normal Execution:**
  - Create vacation with valid person, start, end
  - Check for conflicts between vacations
  - Verify getters return correct values

- **Illegal Inputs:**
  - Null person throws IllegalArgumentException
  - Null start/end dates throw IllegalArgumentException
  - Start date after end date throws IllegalArgumentException

### 6. Calendar Class Tests (PlannerInterface Implementation)
- **Normal Execution:**
  - Add rooms successfully
  - Schedule meetings without conflicts
  - Cancel meetings
  - Book vacations without conflicts
  - Get available rooms for time slots
  - Get available persons for time slots
  - Print room agendas
  - Print person agendas

- **Illegal Inputs/Actions:**
  - Add null room throws IllegalArgumentException
  - Schedule null meeting throws IllegalArgumentException
  - Schedule meeting with unregistered room throws IllegalArgumentException
  - Schedule meeting with invalid dates throws IllegalArgumentException
  - Schedule conflicting meetings throws TimeConflictException
  - Cancel null meeting does nothing
  - Book null person vacation throws IllegalArgumentException
  - Book vacation with invalid dates throws IllegalArgumentException
  - Book conflicting vacations throws TimeConflictException
  - Get available rooms with invalid dates throws IllegalArgumentException
  - Get available persons with invalid dates throws IllegalArgumentException
  - Print agenda for null room/person throws IllegalArgumentException

## Test Implementation Notes
- Use JUnit 4 framework
- Each test method focuses on one scenario
- Expected exceptions are verified using @Test(expected = ...)
- Assertions check exact expected behavior
- Edge cases include boundary dates, empty collections, single-element operations