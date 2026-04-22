package model;

public class BloodRequest {

    private String bloodGroup;
    private String city;
    private int quantity;

    public BloodRequest(String bloodGroup, String city, int quantity) {
        this.bloodGroup = bloodGroup;
        this.city = city;
        this.quantity = quantity;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getCity() {
        return city;
    }

    public int getQuantity() {
        return quantity;
    }
}
