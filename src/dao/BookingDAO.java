package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import model.Booking;
import util.DBConnection;

public class BookingDAO {

    public boolean bookRoom(Booking booking) {

        try {
            Connection con = DBConnection.getConnection();
            String checkRoom = "SELECT price_per_night,status FROM rooms WHERE room_id=?";
            PreparedStatement ps1 = con.prepareStatement(checkRoom);
            ps1.setInt(1, booking.getRoom_id());
            ResultSet rs = ps1.executeQuery();
            if (!rs.next()) {
                System.out.println("Room not found.");
                return false;
            }
            String status = rs.getString("status");
            if (!status.equalsIgnoreCase("Available")) {
                System.out.println("Room is already booked.");
                return false;
            }
            double price = rs.getDouble("price_per_night");
            LocalDate checkIn = LocalDate.parse(booking.getCheck_in());
            LocalDate checkOut = LocalDate.parse(booking.getCheck_out());
            long days = ChronoUnit.DAYS.between(checkIn, checkOut);
            if (days <= 0) {
                System.out.println("Invalid booking dates.");
                return false;
            }
            double totalAmount = price * days;
            String insertBooking = "INSERT INTO bookings(user_id,room_id,check_in,check_out,total_amount,booking_status) VALUES(?,?,?,?,?,?)";
            PreparedStatement ps2 = con.prepareStatement(insertBooking);
            ps2.setInt(1, booking.getUser_id());
            ps2.setInt(2, booking.getRoom_id());
            ps2.setString(3, booking.getCheck_in());
            ps2.setString(4, booking.getCheck_out());
            ps2.setDouble(5, totalAmount);
            ps2.setString(6, "Confirmed");
            int rows = ps2.executeUpdate();
            if (rows > 0) {
                String updateRoom = "UPDATE rooms SET status='Booked' WHERE room_id=?";
                PreparedStatement ps3 = con.prepareStatement(updateRoom);
                ps3.setInt(1, booking.getRoom_id());
                ps3.executeUpdate();
                System.out.println("Total Amount : ₹" + totalAmount);
                return true;
            }
        } 
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
}