package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import model.Hotel;
import util.DBConnection;

public class HotelDAO {
    public boolean addHotel(Hotel hotel){
        String sql = "INSERT INTO hotels(hotel_name, city, address, description, star_rating, contact_number, email) VALUES(?,?,?,?,?,?,?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,hotel.getHotel_name());
            ps.setString(2,hotel.getCity());
            ps.setString(3,hotel.getAddress());
            ps.setString(4,hotel.getDescription());
            ps.setDouble(5,hotel.getStar_rating());
            ps.setString(6,hotel.getContact_number());
            ps.setString(7,hotel.getEmail());
            int rows = ps.executeUpdate();
            return rows>0;

        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public ArrayList<Hotel> viewAllHotels(){
        ArrayList<Hotel>hotels = new ArrayList<>();
        String sql = "select * from hotels";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Hotel hotel = new Hotel();
                hotel.setHotel_id(rs.getInt("hotel_id"));
                hotel.setHotel_name(rs.getString("hotel_name"));
                hotel.setCity(rs.getString("city"));
                hotel.setAddress(rs.getString("address"));
                hotel.setDescription(rs.getString("description"));
                hotel.setStar_rating(rs.getDouble("star_rating"));
                hotel.setContact_number(rs.getString("contact_number"));
                hotel.setEmail(rs.getString("email"));

                hotels.add(hotel);
            }
        } 
        catch (Exception e){
            e.printStackTrace();
        }
        return hotels;
    }
    public boolean updateHotel(Hotel hotel) {
        String sql = "UPDATE hotels SET hotel_name=?, city=?, address=?, description=?, star_rating=?, contact_number=?, email=? WHERE hotel_id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, hotel.getHotel_name());
            ps.setString(2, hotel.getCity());
            ps.setString(3, hotel.getAddress());
            ps.setString(4, hotel.getDescription());
            ps.setDouble(5, hotel.getStar_rating());
            ps.setString(6, hotel.getContact_number());
            ps.setString(7, hotel.getEmail());
            ps.setInt(8, hotel.getHotel_id());

            int rows = ps.executeUpdate();
            return rows > 0;

        } 
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public boolean deleteHotel(int hotelId) {
        String sql = "DELETE FROM hotels WHERE hotel_id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, hotelId);
            int rows = ps.executeUpdate();

            return rows > 0;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public ArrayList<Hotel> searchHotelsByCity(String city) {
        ArrayList<Hotel> hotels = new ArrayList<>();
        String sql = "SELECT * FROM hotels WHERE city=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, city);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Hotel hotel = new Hotel();
                hotel.setHotel_id(rs.getInt("hotel_id"));
                hotel.setHotel_name(rs.getString("hotel_name"));
                hotel.setCity(rs.getString("city"));
                hotel.setAddress(rs.getString("address"));
                hotel.setDescription(rs.getString("description"));
                hotel.setStar_rating(rs.getDouble("star_rating"));
                hotel.setContact_number(rs.getString("contact_number"));
                hotel.setEmail(rs.getString("email"));
                hotels.add(hotel);
            }
        } 
        catch (Exception e){
            e.printStackTrace();
        }
        return hotels;
    }
}
