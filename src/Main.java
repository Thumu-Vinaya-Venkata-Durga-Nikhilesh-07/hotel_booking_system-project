import dao.AdminDAO;
import dao.BookingDAO;
import dao.HotelDAO;
import dao.RoomDAO;
import dao.UserDAO;
import java.util.ArrayList;
import java.util.Scanner;
import model.Admin;
import model.Booking;
import model.Hotel;
import model.Room;
import model.User;



public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=================================");
            System.out.println("     HOTEL BOOKING SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    customerMenu(sc);
                    break;
                case 2:
                    adminMenu(sc);
                    break;
                case 3:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
    public static void customerMenu(Scanner sc) {
        User currentUser = null;
		UserDAO userDao = new UserDAO();
		HotelDAO hotelDao = new HotelDAO();
		RoomDAO roomDao = new RoomDAO();
		BookingDAO bookingDao = new BookingDAO();
        while (true) {
            System.out.println("\n========== CUSTOMER ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Search Hotels");
            System.out.println("4. View Available Rooms");
            System.out.println("5. Book Room");
            System.out.println("6. Booking History");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Back");
            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
					sc.nextLine();
                    System.out.print("First Name : ");
                    String firstName = sc.nextLine();
                    System.out.print("Last Name : ");
                    String lastName = sc.nextLine();
                    System.out.print("Email : ");
                    String email = sc.nextLine();
                    System.out.print("Phone : ");
                    String phone = sc.nextLine();
                    System.out.print("Password : ");
                    String password = sc.nextLine();
                    System.out.print("Address : ");
                    String address = sc.nextLine();
                    User user = new User(
                            0,
                            firstName,
                            lastName,
                            email,
                            phone,
                            password,
                            address
                    );
                    if(userDao.registerUser(user)){
                        System.out.println("Registration Successful.");
                    }
                    else{
                        System.out.println("Registration Failed.");
                    }
                    break;
                case 2:
                    sc.nextLine();
                    System.out.print("Email : ");
                    String loginEmail = sc.nextLine();
                    System.out.print("Password : ");
                    String loginPassword = sc.nextLine();
                    currentUser = userDao.loginUser(loginEmail, loginPassword);
                    if(currentUser != null){
                        System.out.println("Login Successful");
                        System.out.println("Welcome " + currentUser.getFirstName());
                    }
                    else{
                        System.out.println("Invalid Email or Password");
                    }
                    break;
                case 3:
                    if (currentUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter City: ");
                    String city = sc.nextLine();
                    ArrayList<Hotel> hotels = hotelDao.searchHotelsByCity(city);
                    if (hotels.isEmpty()) {
                        System.out.println("No hotels found in " + city);
                    } else {
                        System.out.println("\nHotels in " + city + ":");
                        for (Hotel hotel : hotels) {
                            System.out.println(hotel);
                        }
                    }
                    break;
				case 4:
					if (currentUser == null) {
						System.out.println("Please login first.");
						break;
					}
					System.out.print("Enter Hotel ID: ");
					int hotelId = sc.nextInt();
					ArrayList<Room> rooms = roomDao.availableRooms(hotelId);
					if (rooms.isEmpty()) {
						System.out.println("No Available Rooms.");
					} else {
						System.out.println("\nAvailable Rooms:\n");
						for (Room room : rooms) {
							System.out.println(room);
						}
					}
					break;
				case 5:
					if (currentUser == null) {
						System.out.println("Please login first.");
						break;
					}
					sc.nextLine();
					System.out.print("Enter Room ID: ");
					int roomId = Integer.parseInt(sc.nextLine());
					System.out.print("Enter Check-in Date (yyyy-MM-dd): ");
					String checkIn = sc.nextLine();
					System.out.print("Enter Check-out Date (yyyy-MM-dd): ");
					String checkOut = sc.nextLine();
					Booking booking = new Booking(
							0,
							currentUser.getUserid(),
							roomId,
							checkIn,
							checkOut,
							0,
							"Confirmed"
					);
					if (bookingDao.bookRoom(booking)) {
						System.out.println("Booking Successful.");
					} else {
						System.out.println("Booking Failed.");
					}
					break;
				case 6:
					if (currentUser == null) {
						System.out.println("Please login first.");
						break;
					}
					ArrayList<Booking> bookings = bookingDao.bookingHistory(currentUser.getUserid());
					if (bookings.isEmpty()) {
						System.out.println("No Bookings Found.");
					} else {
						System.out.println("\n===== YOUR BOOKINGS =====\n");
						for(Booking bookingg : bookings) {
							System.out.println("Booking ID : " + bookingg.getBooking_id());
							System.out.println("Room ID    : " + bookingg.getRoom_id());
							System.out.println("Check In   : " + bookingg.getCheck_in());
							System.out.println("Check Out  : " + bookingg.getCheck_out());
							System.out.println("Amount     : ₹" + bookingg.getTotal_amount());
							System.out.println("Status     : " + bookingg.getBooking_status());
							System.out.println("--------------------------------");
						}
					}
					break;
				case 7:
					if (currentUser == null) {
						System.out.println("Please login first.");
						break;
					}
					System.out.print("Enter Booking ID : ");
					int bookingId = sc.nextInt();
					if (bookingDao.cancelBooking(bookingId)) {
						System.out.println("Booking Cancelled Successfully.");
					} else {
						System.out.println("Cancellation Failed.");
					}
					break;
                case 8:
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
    public static void adminMenu(Scanner sc) {
		Admin currentAdmin = null;
		AdminDAO adminDao = new AdminDAO();
		HotelDAO hotelDao = new HotelDAO();
		RoomDAO roomDao = new RoomDAO();
		BookingDAO bookingDao = new BookingDAO();
        while (true) {
            System.out.println("\n========== ADMIN ==========");
			System.out.println("1. login");
            System.out.println("2. Add Hotel");
            System.out.println("3. View Hotels");
            System.out.println("4. Update Hotel");
            System.out.println("5. Delete Hotel");
            System.out.println("6. Add Room");
            System.out.println("7. View Rooms");
            System.out.println("8. Update Room");
            System.out.println("9. Delete Room");
            System.out.println("10. View All Bookings");
            System.out.println("11. Back");
            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();
            switch (choice) {
				case 1:
					sc.nextLine();
					System.out.print("Email: ");
					String email = sc.nextLine();
					System.out.print("Password: ");
					String password = sc.nextLine();
					currentAdmin = adminDao.loginAdmin(email, password);
					if(currentAdmin != null){
						System.out.println("Login Successful");
						System.out.println("Welcome " + currentAdmin.getName());
					}else{
						System.out.println("Invalid Email or Password");
					}
					break;
				case 2:
					if(currentAdmin == null){
						System.out.println("Please login first.");
						break;
					}
					sc.nextLine();
					System.out.print("Hotel Name: ");
					String hotelName = sc.nextLine();
					System.out.print("City: ");
					String city = sc.nextLine();
					System.out.print("Address: ");
					String address = sc.nextLine();
					System.out.print("Description: ");
					String description = sc.nextLine();
					System.out.print("Star Rating: ");
					double rating = sc.nextDouble();
					sc.nextLine();
					System.out.print("Contact Number: ");
					String contact = sc.nextLine();
					System.out.print("Email: ");
					String hotelEmail = sc.nextLine();
					Hotel hotel = new Hotel(
							0,
							hotelName,
							city,
							address,
							description,
							rating,
							contact,
							hotelEmail
					);
					if(hotelDao.addHotel(hotel)){
						System.out.println("Hotel Added Successfully.");
					}else{
						System.out.println("Failed to Add Hotel.");
					}
					break;
				case 3:
					if(currentAdmin == null){
						System.out.println("Please login first.");
						break;
					}
					ArrayList<Hotel> hotels = hotelDao.viewAllHotels();
					if(hotels.isEmpty()){
						System.out.println("No Hotels Found.");
					}else{
						System.out.println("\n===== HOTELS =====\n");
						for(Hotel hotell : hotels){
							System.out.println("Hotel ID : " + hotell.getHotel_id());
							System.out.println("Hotel Name : " + hotell.getHotel_name());
							System.out.println("City : " + hotell.getCity());
							System.out.println("Address : " + hotell.getAddress());
							System.out.println("Rating : " + hotell.getStar_rating());
							System.out.println("-----------------------------------");
						}
					}
					break;
				case 4:
					if(currentAdmin == null){
						System.out.println("Please login first.");
						break;
					}
					sc.nextLine();
					System.out.print("Enter Hotel ID: ");
					int hotelId = Integer.parseInt(sc.nextLine());
					System.out.print("Hotel Name: ");
					String updateName = sc.nextLine();
					System.out.print("City: ");
					String updateCity = sc.nextLine();
					System.out.print("Address: ");
					String updateAddress = sc.nextLine();
					System.out.print("Description: ");
					String updateDescription = sc.nextLine();
					System.out.print("Star Rating: ");
					double updateRating = sc.nextDouble();
					sc.nextLine();
					System.out.print("Contact Number: ");
					String updateContact = sc.nextLine();
					System.out.print("Email: ");
					String updateEmail = sc.nextLine();
					Hotel hotelll = new Hotel(
							hotelId,
							updateName,
							updateCity,
							updateAddress,
							updateDescription,
							updateRating,
							updateContact,
							updateEmail
					);
					if(hotelDao.updateHotel(hotelll)){
						System.out.println("Hotel Updated Successfully.");
					}else{
						System.out.println("Hotel Update Failed.");
					}
					break;
				case 5:
					if(currentAdmin == null){
						System.out.println("Please login first.");
						break;
					}
					System.out.print("Enter Hotel ID: ");
					int hotellId = sc.nextInt();
					if(hotelDao.deleteHotel(hotellId)){
						System.out.println("Hotel Deleted Successfully.");
					}else{
						System.out.println("Hotel Not Found.");
					}
					break;
				case 6:
					if(currentAdmin == null){
						System.out.println("Please login first.");
						break;
					}
					sc.nextLine();
					System.out.print("Hotel ID: ");
					int roomHotelId = Integer.parseInt(sc.nextLine());
					System.out.print("Room Number: ");
					String roomNumber = sc.nextLine();
					System.out.print("Room Type: ");
					String roomType = sc.nextLine();
					System.out.print("Price Per Night: ");
					double price = Double.parseDouble(sc.nextLine());
					System.out.print("Capacity: ");
					int capacity = Integer.parseInt(sc.nextLine());
					System.out.print("Status (Available/Booked): ");
					String status = sc.nextLine();
					Room room = new Room(
							0,
							roomHotelId,
							roomNumber,
							roomType,
							price,
							capacity,
							status
					);
					if(roomDao.addRoom(room)){
						System.out.println("Room Added Successfully.");
					}else{
						System.out.println("Failed to Add Room.");
					}
					break;
				case 7:
					if(currentAdmin == null){
						System.out.println("Please login first.");
						break;
					}
					ArrayList<Room> rooms = roomDao.viewAllRooms();
					if(rooms.isEmpty()){
						System.out.println("No Rooms Found.");
					}else{
						System.out.println("\n===== ROOMS =====\n");
						for(Room roomm : rooms){
							System.out.println("Room ID : " + roomm.getRoom_id());
							System.out.println("Hotel ID : " + roomm.getHotel_id());
							System.out.println("Room Number : " + roomm.getRoom_number());
							System.out.println("Room Type : " + roomm.getRoom_type());
							System.out.println("Price : ₹" + roomm.getPrice());
							System.out.println("Capacity : " + roomm.getCapacity());
							System.out.println("Status : " + roomm.getStatus());
							System.out.println("--------------------------------------");
						}
					}
					break;
				case 8:
					if(currentAdmin == null){
						System.out.println("Please login first.");
						break;
					}
					sc.nextLine();
					System.out.print("Room ID: ");
					int roomId = Integer.parseInt(sc.nextLine());
					System.out.print("Hotel ID: ");
					int updateHotelId = Integer.parseInt(sc.nextLine());
					System.out.print("Room Number: ");
					String updateRoomNumber = sc.nextLine();
					System.out.print("Room Type: ");
					String updateRoomType = sc.nextLine();
					System.out.print("Price: ");
					double updatePrice = Double.parseDouble(sc.nextLine());
					System.out.print("Capacity: ");
					int updateCapacity = Integer.parseInt(sc.nextLine());
					System.out.print("Status: ");
					String updateStatus = sc.nextLine();
					Room roommm = new Room(
							roomId,
							updateHotelId,
							updateRoomNumber,
							updateRoomType,
							updatePrice,
							updateCapacity,
							updateStatus
					);
					if(roomDao.updateRoom(roommm)){
						System.out.println("Room Updated Successfully.");
					}else{
						System.out.println("Room Update Failed.");
					}
					break;
				case 9:
					if(currentAdmin == null){
						System.out.println("Please login first.");
						break;
					}
					System.out.print("Enter Room ID: ");
					int roommId = sc.nextInt();
					if(roomDao.deleteRoom(roommId)){
						System.out.println("Room Deleted Successfully.");
					}else{
						System.out.println("Room Not Found.");
					}
					break;
				case 10:
					if(currentAdmin == null){
						System.out.println("Please login first.");
						break;
					}
					ArrayList<Booking> bookings = bookingDao.viewAllBookings();
					if(bookings.isEmpty()){
						System.out.println("No Bookings Found.");
					}else{
						System.out.println("\n========== BOOKINGS ==========\n");
						for(Booking booking : bookings){
							System.out.println("Booking ID : " + booking.getBooking_id());
							System.out.println("User ID    : " + booking.getUser_id());
							System.out.println("Room ID    : " + booking.getRoom_id());
							System.out.println("Check In   : " + booking.getCheck_in());
							System.out.println("Check Out  : " + booking.getCheck_out());
							System.out.println("Amount     : ₹" + booking.getTotal_amount());
							System.out.println("Status     : " + booking.getBooking_status());
							System.out.println("------------------------------------");
						}
					}
					break;
				case 11:
					return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}