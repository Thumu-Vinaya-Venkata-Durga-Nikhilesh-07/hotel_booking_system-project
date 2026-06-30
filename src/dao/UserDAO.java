package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.DBConnection;
public class UserDAO {
    public boolean registerUser(User user){
        String sql = "insert into users(first_name,last_name,email,phone_number,password,address) values(?,?,?,?,?,?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,user.getFirstName());
            ps.setString(2,user.getLastName());
            ps.setString(3,user.getEmail());
            ps.setString(4,user.getPhone());
            ps.setString(5,user.getPassword());
            ps.setString(6,user.getAddress());
            int rows = ps.executeUpdate();
            return rows>0;
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public User loginUser(String email, String password) {

        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();

                user.setUserid(rs.getInt("user_id"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));
                user.setEmail(rs.getString("email"));
                user.setPhone(rs.getString("phone_number"));
                user.setPassword(rs.getString("password"));
                user.setAddress(rs.getString("address"));

                return user;
            }

        } 
        catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
