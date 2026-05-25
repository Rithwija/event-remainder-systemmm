package com.rithwija;

import java.util.ArrayList;
import java.util.Scanner;

public class reminderManager {

    ArrayList<Event> arr;

    public reminderManager() {

        arr = new ArrayList<>();
    }

    // ================= ADD EVENT =================

    public void addEvent(Event e) {

        arr.add(e);

        System.out.println("✅ Event added!");
    }

    // ================= VIEW EVENTS =================

    public void viewEvents() {

        if (arr.isEmpty()) {

            System.out.println("⚠️ No events to display.");
            return;
        }

        for (int i = 0; i < arr.size(); i++) {

            Event e = arr.get(i);

            System.out.println((i + 1) + ". " + e.getTitle());

            System.out.println("   Description: " + e.getDescription());

            System.out.println("   Date: " + e.getDate());

            System.out.println("   Completed: "
                    + (e.isCompleted() ? "Yes" : "No"));
        }
    }

    // ================= SHOW COMPLETED EVENTS =================

    public void showEventAlreadyHappend() {

        boolean found = false;

        for (Event e : arr) {

            if (e.isCompleted()) {

                System.out.println("✔️ "
                        + e.getTitle()
                        + " - "
                        + e.getDescription());

                found = true;
            }
        }

        if (!found) {

            System.out.println("⚠️ No completed events found.");
        }
    }

    // ================= UPDATE EVENT STATUS =================

    public void updateEventStatus(int index) {

        if (index < 1 || index > arr.size()) {

            System.out.println("❌ Invalid index!");
            return;
        }

        arr.get(index - 1).setCompleted(true);

        System.out.println("✅ Event marked as completed!");
    }

    // ================= REMOVE EVENT =================

    public void removeEvent(int index) {

        if (index < 1 || index > arr.size()) {

            System.out.println("❌ Invalid index!");
            return;
        }

        arr.remove(index - 1);

        System.out.println("🗑️ Event removed.");
    }

    // ================= GET EVENTS =================

    public java.util.List<Event> getEvents() {

        return arr;
    }

    // ================= CONSOLE MODE =================

    public void startConsoleMode() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========== EVENT REMINDER SYSTEM ==========");

            System.out.println("1. Add Event");

            System.out.println("2. View Events");

            System.out.println("3. Show Completed Events");

            System.out.println("4. Mark Event Completed");

            System.out.println("5. Remove Event");

            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    java.time.LocalDate date = java.time.LocalDate.parse(sc.nextLine());
                    Event e = new Event(title, desc, date);

                    addEvent(e);

                    break;

                case 2:

                    viewEvents();

                    break;

                case 3:

                    showEventAlreadyHappend();

                    break;

                case 4:

                    System.out.print("Enter Event Index: ");

                    int completeIndex = sc.nextInt();

                    updateEventStatus(completeIndex);

                    break;

                case 5:

                    System.out.print("Enter Event Index to Remove: ");

                    int removeIndex = sc.nextInt();

                    removeEvent(removeIndex);

                    break;

                case 6:

                    System.out.println("👋 Exiting Application...");

                    return;

                default:

                    System.out.println("❌ Invalid Choice!");
            }
        }
    }
}