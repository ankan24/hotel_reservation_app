import java.util.Scanner;

public class MainMenu {

    public static void mainMenu() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nMain Menu");
            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an account");
            System.out.println("4. Admin");
            System.out.println("5. Exit");

            System.out.print("Please select a number for the menu option: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Find and reserve a room feature coming next...");
                    break;

                case 2:
                    System.out.println("See reservations feature coming next...");
                    break;

                case 3:
                    System.out.println("Create account feature coming next...");
                    break;

                case 4:
                    System.out.println("Admin menu coming next...");
                    break;

                case 5:
                    System.out.println("Thank you for using the Hotel Reservation Application.");
                    System.exit(0);

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}