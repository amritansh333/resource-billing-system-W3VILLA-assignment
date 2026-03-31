//Amritansh Jaiswal USAGE AND BILLING SYSTEM w3Villa Assignment

import java.util.Scanner;
import java.util.HashMap;

public class SimpleBillingSystem {
// hashmap logic for usage rules and flow
//


     // store start time for usage ID
    static HashMap<Integer, Integer> startTimes = new HashMap<>();

    // store which resource is used by which ID
    static HashMap<Integer, String> resourceMap = new HashMap<>();

    // track current users for each resource name
    static HashMap<String, Integer> currentUsage = new HashMap<>();

// resource capacity to check a slot is free
    static HashMap<String, Integer> capacity = new HashMap<>();

    //price
    static int firstHourCost = 30;
    static int additionalHourCost = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // initializing resources with their max limits

          //provide key value pairs for every resources with their maximum allowation
        capacity.put("meeting", 5); //max people allowed are 5
        capacity.put("gym", 2); //here max users allowed are 2
        capacity.put("parking", 4); // maximum vehicle allowd 4

        currentUsage.put("meeting", 0);
        currentUsage.put("gym", 0);
        currentUsage.put("parking", 0);

        while (true) {

        System.out.println("\n ---USAGE AND BILLING SYSTEM---");
            System.out.println("1. Start Usage");
            System.out.println("2. Stop Usage");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");



            int choice = sc.nextInt();
            sc.nextLine();
            
            if (choice == 1) {
                startUsage(sc);
            } else if (choice == 2) {
                stopUsage(sc);
            } else {
                break;
            }
        }

        sc.close();
    }

    // start usage
    public static void startUsage(Scanner sc) {
        System.out.print("Enter Resource ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        // check if resource idd is unique or not
        if (startTimes.containsKey(id)) {
            System.out.println("ID already in use.");
            return;
        }

        System.out.print("Enter resource ( Example : meeting / gym / parking ) : ");
        String resource = sc.nextLine().toLowerCase();

        // check if resource is valid or not
        if (!capacity.containsKey(resource)) {
            System.out.println("Invalid resource.");
            return;
        }

        // check capacity
        if (currentUsage.get(resource) >= capacity.get(resource)) {
            System.out.println("Resource full. Cannot use now.");
            return;
        }

        System.out.print("Enter start time (hh:mm): ");
        String time = sc.nextLine();

        int startMinutes = convertToMinutes(time);

        // store data
        startTimes.put(id, startMinutes);
        resourceMap.put(id, resource);

        // increasing thr usage cnt
        currentUsage.put(resource, currentUsage.get(resource) + 1);

        System.out.println("Usage started for ID: " + id + " on " + resource);
    }

    // stop usage
    public static void stopUsage(Scanner sc) {
        System.out.print("Enter Resource ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!startTimes.containsKey(id)) {
            System.out.println("No active usage found.");
            return;
        }

        System.out.print("Enter end time (hh:mm): ");
        String time = sc.nextLine();

        int endMinutes = convertToMinutes(time);
        int startMinutes = startTimes.get(id);

        if (endMinutes < startMinutes) {
            System.out.println("Invalid time.");
            return;
        }

        // calculate duration
        int totalMinutes = endMinutes - startMinutes;
        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;

        System.out.println("Total Usage Duration: " + hours + " hour(s) and " + minutes + " minute(s)");

        // rounding up to next complete hour for billing
        int billableHours = (totalMinutes + 59) / 60;
        System.out.println("Rounded Billable Hours: " + billableHours);

        // billing calculte
        int totalCost = calculateBill(billableHours);
        System.out.println("Total Bill generated: INR." + totalCost);

        // reduceing usage cnt
        String resource = resourceMap.get(id);
        currentUsage.put(resource, currentUsage.get(resource) - 1);

        // remove id of resources
        startTimes.remove(id);
        resourceMap.remove(id);
    }

    // convert hh mm  to minutes
    public static int convertToMinutes(String time) {
        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);
        return hour * 60 + minute;
    }

    // billing logic
    public static int calculateBill(int hours) {
        if (hours <= 1) {
            return firstHourCost;
        } else {
            return firstHourCost + (hours - 1) * additionalHourCost;
        }
    }
}