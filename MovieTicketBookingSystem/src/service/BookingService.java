package service;

import model.Seat;

public class BookingService implements BookingServiceInterface {

    private Seat[][] seats = new Seat[5][5];


    // Constructor
    public BookingService() {

        for(int i = 0; i < seats.length; i++) {

            for(int j = 0; j < seats[i].length; j++) {

                seats[i][j] = new Seat(i, j);
            }
        }
    }


    // Show Seats
    @Override
    public void showSeats() {

        System.out.println("\n===== AVAILABLE SEATS =====");

        for(int i = 0; i < seats.length; i++) {

            for(int j = 0; j < seats[i].length; j++) {

                if(seats[i][j].isBooked()) {

                    System.out.print("[X] ");
                }
                else {

                    System.out.print("[O] ");
                }
            }

            System.out.println();
        }

        System.out.println("\nO = Available");
        System.out.println("X = Booked");
    }


    // Book Seat
    @Override
    public void bookSeat(String customerName,
                         int row,
                         int col) {

        if(row < 0 || row >= 5 ||
           col < 0 || col >= 5) {

            System.out.println("Invalid Seat Position");
            return;
        }

        if(seats[row][col].isBooked()) {

            System.out.println("Seat Already Booked");
            return;
        }
        seats[row][col].setBooked(true);

        System.out.println(
                "Seat Booked Successfully for "
                + customerName);
    }


    // Cancel Seat
    @Override
    public void cancelSeat(int row, int col) {

        if(row < 0 || row >= 5 ||
           col < 0 || col >= 5) {

            System.out.println("Invalid Seat Position");
            return;
        }
        if(!seats[row][col].isBooked()) {

            System.out.println("Seat Already Empty");
            return;
        }

        seats[row][col].setBooked(false);

        System.out.println("Booking Cancelled Successfully");
    }
                }