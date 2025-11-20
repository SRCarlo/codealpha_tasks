
import java.util.*;
public class HotelSystem {
    static ArrayList<Room> rooms = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));

        while (true) {
            System.out.println("\n1. View Rooms\n2. Book Room\n3. Cancel Booking\n4. Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                for (Room r : rooms)
                    System.out.println("Room " + r.roomNo + " (" + r.type + ") - " + (r.isBooked ? "Booked" : "Available"));
            } else if (choice == 2) {
                System.out.print("Enter room number to book: ");
                int num = sc.nextInt();
                for (Room r : rooms) {
                    if (r.roomNo == num && !r.isBooked) {
                        r.isBooked = true;
                        System.out.println("Room booked successfully!");
                    }
                }
            } else if (choice == 3) {
                System.out.print("Enter room number to cancel: ");
                int num = sc.nextInt();
                for (Room r : rooms) {
                    if (r.roomNo == num && r.isBooked) {
                        r.isBooked = false;
                        System.out.println("Booking canceled!");
                    }
                }
            } else {
                System.out.println("Goodbye!");
                break;
            }
        }
    }
}