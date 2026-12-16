// Topic - 9 : Hotel Room Booking

/*
 * HOTEL ROOM BOOKING
 *
 * This program models hotel rooms with private state,
 * constructor initialization, and controlled booking operations.
 */

class HotelRoom {
    private int roomNumber;
    private double rate;
    private boolean booked;

    HotelRoom(int roomNumber, double rate) {
        this.roomNumber = roomNumber;
        this.rate = rate;
    }

    boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }

    double calculateBill(int nights) {
        return nights > 0 ? nights * rate : 0;
    }

    void display() {
        System.out.println("Room " + roomNumber + " : " + (booked ? "Booked" : "Available"));
    }
}

public class HotelRoomBooking {
    public static void main(String[] args) {
        // Booking a Room and Calculating the Bill
        HotelRoom room = new HotelRoom(204, 3200);
        room.display();
        System.out.println("Booking Successful : " + room.book());
        room.display();
        System.out.println("Bill : Rs. " + room.calculateBill(3));
    }
}
