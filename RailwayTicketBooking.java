
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Train {
    int trainNumber;
    String trainName;
    String source;
    String destination;
    int availableSeats;
    double ticketPrice;

    Train(int trainNumber, String trainName,
        String source, String destination,
        int availableSeats, double ticketPrice) {

        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.availableSeats = availableSeats;
        this.ticketPrice = ticketPrice;
    }

    void displayTrain() {
        System.out.println(trainNumber + " | " + trainName
                + " | " + source + " -> " + destination
                + " | Seats: " + availableSeats
                + " | Rs." + ticketPrice);
    }
}

class Passenger {
    String name;
    int age;
    String gender;
    String pnr;
    Train train;

    Passenger(String name, int age, String gender,
            String pnr, Train train) {

        this.name = name;
        this.age = age;
        this.gender = gender;
        this.pnr = pnr;
        this.train = train;
    }

    void displayTicket() {
        System.out.println("\n===== BOOKING CONFIRMATION =====");
        System.out.println("PNR Number: " + pnr);
        System.out.println("Passenger Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Train Name: " + train.trainName);
        System.out.println("Train Number: " + train.trainNumber);
        System.out.println("Route: " + train.source + " -> "
                + train.destination);
        System.out.println("Ticket Price: Rs." + train.ticketPrice);
        System.out.println("Status: CONFIRMED");
        System.out.println("================================");
    }
}

public class RailwayTicketBooking {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Train> trains = new ArrayList<>();
    static ArrayList<Passenger> bookings = new ArrayList<>();

    static Random random = new Random();

    static void addTrains() {

        trains.add(new Train(101, "Express Express",
                "Bangalore", "Chennai", 50, 450));

        trains.add(new Train(102, "Super Fast",
                "Bangalore", "Hyderabad", 40, 550));

        trains.add(new Train(103, "City Express",
                "Chennai", "Mumbai", 30, 700));

        trains.add(new Train(104, "Intercity Express",
                "Bangalore", "Mysore", 60, 150));
    }

    static void displayTrains() {

        System.out.println("\n===== AVAILABLE TRAINS =====");

        for (Train train : trains) {
            train.displayTrain();
        }
    }

    static void searchTrain() {

        sc.nextLine();

        System.out.print("Enter source: ");
        String source = sc.nextLine();

        System.out.print("Enter destination: ");
        String destination = sc.nextLine();

        boolean found = false;

        for (Train train : trains) {

            if (train.source.equalsIgnoreCase(source)
                    && train.destination.equalsIgnoreCase(destination)) {

                train.displayTrain();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No trains found!");
        }
    }

    static void bookTicket() {

        displayTrains();

        System.out.print("\nEnter train number: ");
        int number = sc.nextInt();

        Train selectedTrain = null;

        for (Train train : trains) {

            if (train.trainNumber == number) {
                selectedTrain = train;
                break;
            }
        }

        if (selectedTrain == null) {
            System.out.println("Invalid train number!");
            return;
        }

        if (selectedTrain.availableSeats <= 0) {
            System.out.println("No seats available!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter gender: ");
        String gender = sc.nextLine();

        if (name.trim().isEmpty() || age <= 0 || age > 120
                || gender.trim().isEmpty()) {

            System.out.println("Invalid passenger details!");
            return;
        }

        String pnr = "PNR" + (100000 + random.nextInt(900000));

        Passenger passenger = new Passenger(
                name, age, gender, pnr, selectedTrain);

        bookings.add(passenger);

        selectedTrain.availableSeats--;

        System.out.println("\nTicket booked successfully!");

        passenger.displayTicket();
    }

    static void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }

        System.out.println("\n===== BOOKED TICKETS =====");

        for (Passenger passenger : bookings) {
            passenger.displayTicket();
        }
    }

    static void cancelTicket() {

        sc.nextLine();

        System.out.print("Enter PNR number: ");
        String pnr = sc.nextLine();

        for (int i = 0; i < bookings.size(); i++) {

            Passenger passenger = bookings.get(i);

            if (passenger.pnr.equalsIgnoreCase(pnr)) {

                passenger.train.availableSeats++;

                bookings.remove(i);

                System.out.println("Ticket cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking not found!");
    }

    public static void main(String[] args) {

        addTrains();

        while (true) {

            System.out.println("\n==================================");
            System.out.println("   RAILWAY TICKET BOOKING SYSTEM");
            System.out.println("==================================");

            System.out.println("1. View Available Trains");
            System.out.println("2. Search Trains");
            System.out.println("3. Book Ticket");
            System.out.println("4. View Bookings");
            System.out.println("5. Cancel Ticket");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayTrains();
                    break;

                case 2:
                    searchTrain();
                    break;

                case 3:
                    bookTicket();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    cancelTicket();
                    break;

                case 6:
                    System.out.println("Thank you for using Railway Booking System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
