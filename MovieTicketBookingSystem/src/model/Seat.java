package model;

public class Seat {

    private int row;
    private int col;
    private boolean booked;

    public Seat(int row, int col) {

        this.row = row;
        this.col = col;
        this.booked = false;
    }
    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}