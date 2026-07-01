package model;

public class Room {
    private int room_id;
    private int hotel_id;
    private String room_number;
    private String room_type;
    private double price;
    private int capacity;
    private String status;
    public Room(){
    }
    public Room(int room_id,int hotel_id,String room_number,String room_type,double price,int capacity,String status){
        this.room_id = room_id;
        this.hotel_id = hotel_id;
        this.room_number = room_number;
        this.room_type = room_type;
        this.price = price;
        this.capacity = capacity;
        this.status = status;
    }
    public int getRoom_id() {
        return room_id;
    }
    public void setRoom_id(int room_id) {
        this.room_id = room_id;
    }
    public int getHotel_id() {
        return hotel_id;
    }
    public void setHotel_id(int hotel_id) {
        this.hotel_id = hotel_id;
    }
    public String getRoom_number() {
        return room_number;
    }
    public void setRoom_number(String room_number) {
        this.room_number = room_number;
    }
    public String getRoom_type() {
        return room_type;
    }
    public void setRoom_type(String room_type) {
        this.room_type = room_type;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    @Override
    public String toString() {
        return "Room [room_id=" + room_id + ", hotel_id=" + hotel_id + ", room_number=" + room_number + ", room_type="
                + room_type + ", price=" + price + ", capacity=" + capacity + ", status=" + status + "]";
    }
}
