import dao.HotelDAO;

public class Main {

    public static void main(String[] args) {

        HotelDAO dao = new HotelDAO();

        if (dao.deleteHotel(1)) {
            System.out.println("Hotel Deleted Successfully");
        } else {
            System.out.println("Hotel Not Found");
        }
    }
}