package util;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection{
    private static final String URL = "jdbc:mysql://localhost:3306/hotel_booking";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "abCdef07()";
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(URL,USERNAME,PASSWORD);
        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
}