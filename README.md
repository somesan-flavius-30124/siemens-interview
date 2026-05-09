# siemens-interview
# Java Train Ticketing System

## Overview
This is a Java-based console application designed to manage train schedules, routes, and ticket bookings. It supports customer actions (searching routes, booking tickets) and administrator actions (managing routes/trains, viewing bookings, and handling delays).

As per the requirements, email notifications (for booking confirmations and delays) are simulated using console output.

## Features Supported
*   **Booking Management**: Book one or multiple tickets. Validates capacity to prevent overbooking.
*   **Email Simulation**: Console printouts simulate email notifications for bookings and delays.
*   **Route Finding**: Searches for direct routes and 1-stop changeover routes between stations using time-aware logic (ensuring the connecting train departs after the first train arrives).
*   **Admin Tools**:
    * Add/Remove/Modify routes and trains.
    * View all bookings for a specific train.
    * Register delays and automatically notify affected passengers.

## Logic Simplifications for this Scope
*   **Capacity**: Capacity is handled on a per-train basis rather than a per-segment basis for simplicity.
*   **In-Memory Storage**: Data is stored in memory using standard Java Collections (`HashMap`, `ArrayList`) instead of a database.

---

## Input / Output Examples

### 1. Finding Routes (Direct and Changeover)
**Input (Action):** `findRoutes("Station A", "Station C")`
**Output:**
```text
--- Search Results: Station A -> Station C ---
DIRECT: Train TRN1 departs Station A at 10:00, arrives Station C at 12:00
CHANGEOVER: 
  1. Train TRN2 departs Station A at 09:00, arrives Station B at 10:30
  2. Change to Train TRN3 departing Station B at 11:00, arriving Station C at 11:45