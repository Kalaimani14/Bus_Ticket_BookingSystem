import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("\n ***Hello, World ***!");

        BookingSystem system = new BookingSystem();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Bus Ticket Booking System ---");
            System.out.println("1. View Buses");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    system.showAvailableBuses();
                    break;
                case 2:
                    System.out.print("Enter your name: ");
                    sc.nextLine();  // consume newline
                    String name = sc.nextLine();
                    System.out.print("Enter your age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Bus ID: ");
                    int busId = sc.nextInt();
                    System.out.print("Enter number of seats: ");
                    int seats = sc.nextInt();
                    system.bookTicket(name, age, busId, seats);
                    break;
                case 3:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);

        sc.close();
    }
}
