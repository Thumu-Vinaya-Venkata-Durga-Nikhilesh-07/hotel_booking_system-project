package model;

public class Booking {
    private int booking_id;
    private int user_id;
    private int room_id;
    private String check_in;
    private String check_out;
    private double total_amount;
    private String booking_status;
    public Booking() {
    }
    public Booking(int booking_id, int user_id, int room_id,
                   String check_in, String check_out,
                   double total_amount, String booking_status) {
        this.booking_id = booking_id;
        this.user_id = user_id;
        this.room_id = room_id;
        this.check_in = check_in;
        this.check_out = check_out;
        this.total_amount = total_amount;
        this.booking_status = booking_status;
    }
    public int getBooking_id() {
        return booking_id;
    }
    public void setBooking_id(int booking_id) {
        this.booking_id = booking_id;
    }
    public int getUser_id() {
        return user_id;
    }
    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
    public int getRoom_id() {
        return room_id;
    }
    public void setRoom_id(int room_id) {
        this.room_id = room_id;
    }
    public String getCheck_in() {
        return check_in;
    }
    public void setCheck_in(String check_in) {
        this.check_in = check_in;
    }
    public String getCheck_out() {
        return check_out;
    }
    public void setCheck_out(String check_out) {
        this.check_out = check_out;
    }
    public double getTotal_amount() {
        return total_amount;
    }
    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }
    public String getBooking_status() {
        return booking_status;
    }
    public void setBooking_status(String booking_status) {
        this.booking_status = booking_status;
    }
    @Override
    public String toString() {
        return "Booking [booking_id=" + booking_id +
                ", user_id=" + user_id +
                ", room_id=" + room_id +
                ", check_in=" + check_in +
                ", check_out=" + check_out +
                ", total_amount=" + total_amount +
                ", booking_status=" + booking_status + "]";
    }
}