package model;

public class Booking {

    private String customerName;
    private int row;
    private int col;

    public Booking(String customerName, int row, int col) {

        this.customerName = customerName;
        this.row = row;
        this.col = col;
    }
    public String getCustomerName() {
        return customerName;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}