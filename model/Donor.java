package model;

public class Donor extends Person {

    private String bloodGroup;
    private boolean available;

    public Donor(String name, String phone, String city,
                 String bloodGroup, boolean available) {
        super(name, phone, city);
        this.bloodGroup = bloodGroup;
        this.available = available;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public void displayInfo() {
        System.out.println(
            getName() + " | " +
            bloodGroup + " | " +
            getCity() + " | Available: " + available
        );
    }
}

