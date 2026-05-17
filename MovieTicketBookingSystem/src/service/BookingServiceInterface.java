package service;

public interface BookingServiceInterface {

    void showSeats();

    void bookSeat(String customerName, int row, int col);

    void cancelSeat(int row, int col);
}