import java.util.*;
import java.io.*;

class Reservation {
    private int roomNumber;
    private String customerName;
    private int days;

    public Reservation(int roomNumber, String customerName, int days) {
        this.roomNumber = roomNumber;
        this.customerName = customerName;
        this.days = days;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getDays() {
        return days;
    }

    public double calculateBill() {
        return days * 1500;
    }

    @Override
    public String toString() {
        return roomNumber + "\t" + customerName + "\t" + days + "\t₹" + calculateBill();
    }
}

public class HotelReservationSystem {

    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Search Reservation");
            System.out.println("5. View All Reservations");
            System.out.println("6. Calculate Bill");
            System.out.println("7. Save Data");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelReservation();
                    break;

                case 4:
                    searchReservation();
                    break;

                case 5:
                    displayReservations();
                    break;

                case 6:
                    calculateBill();
                    break;

                case 7:
                    saveData();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 8);
    }

    static void viewRooms() {

        System.out.println("\nAvailable Rooms");
        for(int i = 101; i <= 110; i++) {

            boolean booked = false;

            for(Reservation r : reservations) {
                if(r.getRoomNumber() == i) {
                    booked = true;
                    break;
                }
            }

            if(!booked) {
                System.out.println("Room " + i);
            }
        }
    }

    static void bookRoom() {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        for(Reservation r : reservations) {
            if(r.getRoomNumber() == roomNo) {
                System.out.println("Room Already Booked!");
                return;
            }
        }

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();

        reservations.add(new Reservation(roomNo, name, days));

        System.out.println("Room Booked Successfully!");
    }

    static void cancelReservation() {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        Iterator<Reservation> iterator = reservations.iterator();

        while(iterator.hasNext()) {

            Reservation r = iterator.next();

            if(r.getRoomNumber() == roomNo) {
                iterator.remove();
                System.out.println("Reservation Cancelled.");
                return;
            }
        }

        System.out.println("Reservation Not Found.");
    }

    static void searchReservation() {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        for(Reservation r : reservations) {

            if(r.getRoomNumber() == roomNo) {

                System.out.println("\nReservation Found");
                System.out.println("Room No : " + r.getRoomNumber());
                System.out.println("Customer : " + r.getCustomerName());
                System.out.println("Days : " + r.getDays());

                return;
            }
        }

        System.out.println("Reservation Not Found.");
    }

    static void displayReservations() {

        if(reservations.isEmpty()) {
            System.out.println("No Reservations Found.");
            return;
        }

        System.out.println("\nRoom\tCustomer\tDays\tBill");

        for(Reservation r : reservations) {
            System.out.println(r);
        }
    }

    static void calculateBill() {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        for(Reservation r : reservations) {

            if(r.getRoomNumber() == roomNo) {

                System.out.println("Customer Name : " + r.getCustomerName());
                System.out.println("Total Bill : ₹" + r.calculateBill());

                return;
            }
        }

        System.out.println("Reservation Not Found.");
    }

    static void saveData() {

        try {

            FileWriter fw = new FileWriter("HotelReservations.txt");

            for(Reservation r : reservations) {
                fw.write(r.toString() + "\n");
            }

            fw.close();

            System.out.println("Data Saved Successfully.");

        } catch(Exception e) {

            System.out.println("Error Saving File.");
        }
    }
}