package model;

public class Hotel {
    private int hotel_id;
    private String hotel_name;
    private String city;
    private String address;
    private String description;
    private double star_rating;  
    private String contact_number;
    private String email;
    public Hotel(){
    }
    public Hotel(int hotel_id,String hotel_name,String city,String address,String description,double star_rating,String contact_number,String email){
        this.hotel_id=hotel_id;
        this.hotel_name = hotel_name;
        this.city=city;
        this.address = address;
        this.description = description;
        this.star_rating = star_rating;
        this.contact_number = contact_number;
        this.email = email;
    }
    public int getHotel_id() {
        return hotel_id;
    }
    public void setHotel_id(int hotel_id) {
        this.hotel_id = hotel_id;
    }
    public String getHotel_name() {
        return hotel_name;
    }
    public void setHotel_name(String hotel_name) {
        this.hotel_name = hotel_name;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public double getStar_rating() {
        return star_rating;
    }
    public void setStar_rating(double star_rating) {
        this.star_rating = star_rating;
    }
    public String getContact_number() {
        return contact_number;
    }
    public void setContact_number(String contact_number) {
        this.contact_number = contact_number;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {
        return "Hotel [hotel_id=" + hotel_id + ", hotel_name=" + hotel_name + ", city=" + city + ", address=" + address
                + ", description=" + description + ", star_rating=" + star_rating + ", contact_number=" + contact_number
                + ", email=" + email + "]";
    }
}
