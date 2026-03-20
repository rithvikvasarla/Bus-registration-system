import java.util.Scanner;

public class BusReservationSystem {

    static char[][] seats = new char[5][4];
    static String[][] passengers = new String[5][4];

    static int ticketCounter = 1001; // Auto ticket number
    public static void initializeSeats() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                seats[i][j] = 'O';
                passengers[i][j] = "";
            }
        }
    }
    public static void displaySeats() {
        System.out.println("\nSeat Layout (O = Available, X = Booked)");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void bookSeats(Scanner sc) {
        System.out.print("Enter number of passengers: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nPassenger " + (i + 1));
            displaySeats();
            System.out.print("Enter row (1-5): ");
            int row = sc.nextInt() - 1;

            System.out.print("Enter column (1-4): ");
            int col = sc.nextInt() - 1;
            sc.nextLine();

            if (seats[row][col] == 'O') {
                System.out.print("Enter passenger name: ");
                String name = sc.nextLine();

                seats[row][col] = 'X';
                passengers[row][col] = name;

                int ticketNumber = ticketCounter++;
                printTicket(row, col, name, ticketNumber);

            } else {
                System.out.println(" Seat already booked! Try another.");
                i--; // retry same passenger
            }
        }
    }

    public static void cancelSeat(int row, int col) {
        if (seats[row][col] == 'X') {
            seats[row][col] = 'O';
            passengers[row][col] = "";
            System.out.println("Seat cancelled successfully!");
        } else {
            System.out.println("Seat is not booked!");
        }
    }

    public static void printTicket(int row, int col, String name, int ticketNumber) {
        System.out.println("\n===== TICKET =====");
        System.out.println("Ticket No       : " + ticketNumber);
        System.out.println("Passenger Name  : " + name);
        System.out.println("Seat Number     : Row " + (row + 1) + ", Column " + (col + 1));
        System.out.println("Bus Name        : Express Bus");
        System.out.println("Status          : Confirmed");
        System.out.println("==================\n");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initializeSeats();

        int choice;

        do {
            System.out.println("\n===== BUS RESERVATION SYSTEM =====");
            System.out.println("1. View Seats");
            System.out.println("2. Book Seats (Multiple)");
            System.out.println("3. Cancel Seat");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displaySeats();
                    break;

                case 2:
                    bookSeats(sc);
                    break;

                case 3:
                    displaySeats();
                    System.out.print("Enter row (1-5): ");
                    int row = sc.nextInt() - 1;
                    System.out.print("Enter column (1-4): ");
                    int col = sc.nextInt() - 1;
                    cancelSeat(row, col);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
