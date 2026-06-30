package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Admin;
import util.DBConnection;

public class AdminDAO {
    public Admin loginAdmin(String email,String password){
        String sql = "select * from admin where email = ? and password = ?";
        try {
            Connection con=DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,email);
            ps.setString(2,password);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Admin admin = new Admin();
                admin.setAdminid(rs.getInt("admin_id"));
                admin.setName(rs.getString("useraname"));
                admin.setEmail(rs.getString("email"));
                admin.setPassword(rs.getString("password"));
                return admin;
            }
        } 
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }   
}