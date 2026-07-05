package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Room;
import util.DBConnection;

public class RoomDAO {
    public boolean addRoom(Room room){
        String sql = "insert into rooms(hotel_id,room_number,room_type,price_per_night,capacity,status)values(?,?,?,?,?,?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, room.getHotel_id());
            ps.setString(2,room.getRoom_number());
            ps.setString(3,room.getRoom_type());
            ps.setDouble(4,room.getPrice());
            ps.setInt(5,room.getCapacity());
            ps.setString(6,room.getStatus());
            int row = ps.executeUpdate();
            return row>0;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public ArrayList<Room> viewAllRooms() {
        ArrayList<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Room room = new Room();
                room.setRoom_id(rs.getInt("room_id"));
                room.setHotel_id(rs.getInt("hotel_id"));
                room.setRoom_number(rs.getString("room_number"));
                room.setRoom_type(rs.getString("room_type"));
                room.setPrice(rs.getDouble("price_per_night"));
                room.setCapacity(rs.getInt("capacity"));
                room.setStatus(rs.getString("status"));
                rooms.add(room);
            }
        } 
        catch(Exception e){
            e.printStackTrace();
        }
        return rooms;
    }
    public boolean updateRoom(Room room) {
        String sql = "UPDATE rooms SET hotel_id=?, room_number=?, room_type=?, price_per_night=?, capacity=?, status=? WHERE room_id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, room.getHotel_id());
            ps.setString(2, room.getRoom_number());
            ps.setString(3, room.getRoom_type());
            ps.setDouble(4, room.getPrice());
            ps.setInt(5, room.getCapacity());
            ps.setString(6, room.getStatus());
            ps.setInt(7, room.getRoom_id());
            int rows = ps.executeUpdate();
            return rows > 0;
        } 
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public boolean deleteRoom(int roomId) {
        String sql = "DELETE FROM rooms WHERE room_id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roomId);
            int rows = ps.executeUpdate();
            return rows > 0;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public ArrayList<Room> availableRooms(int hotelId) {
        ArrayList<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE hotel_id=? AND status='Available'";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, hotelId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Room room = new Room();
                room.setRoom_id(rs.getInt("room_id"));
                room.setHotel_id(rs.getInt("hotel_id"));
                room.setRoom_number(rs.getString("room_number"));
                room.setRoom_type(rs.getString("room_type"));
                room.setPrice(rs.getDouble("price_per_night"));
                room.setCapacity(rs.getInt("capacity"));
                room.setStatus(rs.getString("status"));
                rooms.add(room);
            }
        } 
        catch (Exception e){
            e.printStackTrace();
        }
        return rooms;
    }
}