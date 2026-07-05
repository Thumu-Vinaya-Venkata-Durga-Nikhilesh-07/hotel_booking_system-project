package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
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
    public boolean cancelBooking(int bookingId) {
        try {
            Connection con = DBConnection.getConnection();
            String getRoom = "SELECT room_id FROM bookings WHERE booking_id=?";
            PreparedStatement ps1 = con.prepareStatement(getRoom);
            ps1.setInt(1, bookingId);
            ResultSet rs = ps1.executeQuery();
            if(!rs.next()){
                System.out.println("Booking not found.");
                return false;
            }
            int roomId = rs.getInt("room_id");
            String cancelBooking = "UPDATE bookings SET booking_status='Cancelled' WHERE booking_id=?";
            PreparedStatement ps2 = con.prepareStatement(cancelBooking);
            ps2.setInt(1, bookingId);
            int rows = ps2.executeUpdate();
            if(rows > 0){
                String updateRoom = "UPDATE rooms SET status='Available' WHERE room_id=?";
                PreparedStatement ps3 = con.prepareStatement(updateRoom);
                ps3.setInt(1, roomId);
                ps3.executeUpdate();
                return true;
            }
        } 
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public ArrayList<Booking> viewAllBookings() {
        ArrayList<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setBooking_id(rs.getInt("booking_id"));
                booking.setUser_id(rs.getInt("user_id"));
                booking.setRoom_id(rs.getInt("room_id"));
                booking.setCheck_in(rs.getString("check_in"));
                booking.setCheck_out(rs.getString("check_out"));
                booking.setTotal_amount(rs.getDouble("total_amount"));
                booking.setBooking_status(rs.getString("booking_status"));
                bookings.add(booking);
            }
        } 
        catch (Exception e){
            e.printStackTrace();
        }
        return bookings;
    }
    public ArrayList<Booking> bookingHistory(int userId) {
        ArrayList<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE user_id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setBooking_id(rs.getInt("booking_id"));
                booking.setUser_id(rs.getInt("user_id"));
                booking.setRoom_id(rs.getInt("room_id"));
                booking.setCheck_in(rs.getString("check_in"));
                booking.setCheck_out(rs.getString("check_out"));
                booking.setTotal_amount(rs.getDouble("total_amount"));
                booking.setBooking_status(rs.getString("booking_status"));
                bookings.add(booking);
            }
        } 
        catch(Exception e){
            e.printStackTrace();
        }
        return bookings;
    }
}