package main;
import java.util.Scanner;

import service.BookingService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookingService service = new BookingService();

        while(true) {

            System.out.println(
                    "\n===== MOVIE TICKET BOOKING SYSTEM =====");

            System.out.println("1. Show Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Seat");
            System.out.println("4. Exit");

            System.out.print("Enter Choice : ");

            int choice;

            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch(NumberFormatException e) {

                System.out.println(
                        "Invalid Input! Enter Numbers Only.");

                continue;
            }


            // SHOW SEATS
            if(choice == 1) {

                service.showSeats();
            }


            // BOOK SEAT
            else if(choice == 2) {

                System.out.print("Enter Customer Name : ");
                String name = sc.nextLine();

                int row;
                int col;
                try {

                    System.out.print("Enter Row (0-4) : ");
                    row = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Column (0-4) : ");
                    col = Integer.parseInt(sc.nextLine());

                } catch(NumberFormatException e) {

                    System.out.println("Invalid Input");
                    continue;
                }

                service.bookSeat(name, row, col);
            }


            // CANCEL SEAT
            else if(choice == 3) {

                int row;
                int col;

                try {

                    System.out.print("Enter Row (0-4) : ");
                    row = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Column (0-4) : ");
                    col = Integer.parseInt(sc.nextLine());

                } catch(NumberFormatException e) {
                    System.out.println("Invalid Input");
                    continue;
                }

                service.cancelSeat(row, col);
            }


            // EXIT
            else if(choice == 4) {

                System.out.println("Thank You");
                break;
            }
         // INVALID MENU
            else {

                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}
               