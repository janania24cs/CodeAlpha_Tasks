import java.util.Scanner;

class Hotel {

    int standardRooms = 5;
    int deluxeRooms = 3;
    int suiteRooms = 2;

    void showRooms() {
        System.out.println("\nAvailable Rooms:");
        System.out.println("1. Standard Rooms : " + standardRooms + " (Rs.1000/day)");
        System.out.println("2. Deluxe Rooms   : " + deluxeRooms + " (Rs.2000/day)");
        System.out.println("3. Suite Rooms    : " + suiteRooms + " (Rs.3000/day)");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();
        int choice;

        while (true) {
            System.out.println("\n--- Hotel Reservation Menu ---");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            if (choice == 1) {
                hotel.showRooms();
            } 
            else if (choice == 2) {
                hotel.showRooms();
                System.out.print("Select Room Type (1-3): ");
                int type = sc.nextInt();

                System.out.print("Enter number of days: ");
                int days = sc.nextInt();

                int bill = 0;

                switch (type) {
                    case 1:
                        if (hotel.standardRooms > 0) {
                            hotel.standardRooms--;
                            bill = days * 1000;
                        }
                        break;

                    case 2:
                        if (hotel.deluxeRooms > 0) {
                            hotel.deluxeRooms--;
                            bill = days * 2000;
                        }
                        break;

                    case 3:
                        if (hotel.suiteRooms > 0) {
                            hotel.suiteRooms--;
                            bill = days * 3000;
                        }
                        break;

                    default:
                        System.out.println("Invalid room type");
                }

                if (bill > 0) {
                    System.out.println("Room booked successfully!");
                    System.out.println("Total Bill: Rs." + bill);
                } else {
                    System.out.println("Room not available!");
                }
            } 
            else if (choice == 3) {
                System.out.println("Thank you for using Hotel Reservation System!");
                break;
            } 
            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}