import api.AdminResource;
import model.Customer;
import model.IRoom;

import java.util.Collection;
import java.util.Scanner;

public class AdminMenu {

    private static final AdminResource adminResource = AdminResource.getInstance();

    public static void adminMenu() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nAdmin Menu");
            System.out.println("1. See all Customers");
            System.out.println("2. See all Rooms");
            System.out.println("3. See all Reservations");
            System.out.println("4. Add a Room");
            System.out.println("5. Back to Main Menu");

            System.out.print("Please select a number for the menu option: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    Collection<Customer> customers = adminResource.getAllCustomers();
                    for (Customer customer : customers) {
                        System.out.println(customer);
                    }
                    break;

                case 2:
                    Collection<IRoom> rooms = adminResource.getAllRooms();
                    for (IRoom room : rooms) {
                        System.out.println(room);
                    }
                    break;

                case 3:
                    adminResource.displayAllReservations();
                    break;

                case 4:
                    System.out.println("Add room feature coming next...");
                    break;

                case 5:
                    MainMenu.mainMenu();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}