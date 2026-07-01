import dao.BookingDAO;
import model.Booking;

public class Main {

    public static void main(String[] args) {

        Booking booking = new Booking(
                0,
                2,              // Existing user_id
                3,              // Existing room_id
                "2026-07-10",
                "2026-07-15",
                0,
                "Confirmed"
        );

        BookingDAO dao = new BookingDAO();

        if (dao.bookRoom(booking)) {
            System.out.println("Room Booked Successfully");
        } else {
            System.out.println("Booking Failed");
        }
    }
}