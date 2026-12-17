
import java.util.Scanner;

public class EventManagement {

    static String[] eventNames = new String[50];
    static String[] participantNames = new String[50];
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== EVENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Event");
            System.out.println("2. Register Participant");
            System.out.println("3. View Events");
            System.out.println("4. View Participants");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count < eventNames.length) {
                        System.out.print("Enter Event Name: ");
                        eventNames[count] = sc.nextLine();

                        participantNames[count] = "Not Registered";
                        count++;

                        System.out.println("Event Created Successfully!");
                    } else {
                        System.out.println("Event List is Full!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No Events Available!");
                    } else {
                        System.out.println("Available Events:");

                        for (int i = 0; i < count; i++) {
                            System.out.println((i + 1) + ". " + eventNames[i]);
                        }

                        System.out.print("Select Event Number: ");
                        int eventChoice = sc.nextInt();
                        sc.nextLine();

                        if (eventChoice >= 1 && eventChoice <= count) {
                            int index = eventChoice - 1;

                            if (participantNames[index].equals("Not Registered")) {
                                System.out.print("Enter Participant Name: ");
                                participantNames[index] = sc.nextLine();

                                System.out.println("Registration Successful!");
                            } else {
                                System.out.println("Participant Already Registered!");
                            }
                        } else {
                            System.out.println("Invalid Event Number!");
                        }
                    }
                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("No Events Found!");
                    } else {
                        System.out.println("\nEvent List:");

                        for (int i = 0; i < count; i++) {
                            System.out.println((i + 1) + ". " + eventNames[i]);
                        }
                    }
                    break;

                case 4:
                    if (count == 0) {
                        System.out.println("No Participants Found!");
                    } else {
                        System.out.println("\nParticipant Details:");

                        for (int i = 0; i < count; i++) {
                            System.out.println(eventNames[i] + " : "
                                    + participantNames[i]);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
