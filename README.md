# Resource Usage and Billing System

## Overview

this is a Java-based program to manage shared resources and calculate billing based on usage time.

the system allows users to:
- Start using a resource using a unique ID
- Stop usage and calculate total time and bill
- Handle multiple shared resources with limited capacity

The three resources implemented are:
1. Meeting Room (max 5 users)
2. Gym Machine (max 2 users)
3. Parking Area (max 4 users)

---

## Approach and Logic

I kept the solution simple and focused on core logic instead of adding unnecessary complexity.

- Each usage is identified using a unique ID provided by the user
- When a user starts using a resource:
  - The system checks if the resource has available capacity
  - If yes, it stores the start time
- When the user stops:
  - The system calculates total duration in minutes
  - Converts it into hours and minutes
  - Rounds it up to the nearest hour for billing

### Billing Rules:
- First hour → inr 30
- Each additional hour → inr 10


---

## Data Structures Used

I used HashMap to keep things simple and efficient:

- startTimes → stores start time for each unique ID
- resourceMap → stores which resource is used by which ID
- currentUsage → tracks how many users are currently using each resource
- capacity → stores max allowed users for each resource


---

## How to Run 

1. Open the project in VS Code (or any Java IDE)
2. Make sure Java is installed
3. Compile the file:

   javac SimpleBillingSystem.java

4. Run the program:

   java SimpleBillingSystem

---

## How to Test

Follow these steps:

1. Start usage:
   - Enter choice 1
   - Enter unique ID (e.g., 101)
   - Enter resource (meeting/gym/parking)
   - Enter start time (e.g., 10:00)

2. Stop usage:
   - Enter choice 2
   - Enter same ID
   - Enter end time (e.g., 11:20)

Expected Output:
- Duration: 1 hour 20 minutes
- Rounded Hours: 2
- Total Bill: ₹40

---

## notes

- This is an in-memory implementation (no database used)
- Focus was on clarity and simplicity
- Can be extended further using OOP or APIs
- ui implementation may be done.

---------------------------------------------------------
