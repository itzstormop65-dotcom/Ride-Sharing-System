package models.users;

public class Rider extends User {
    private String savedAddress;

    public Rider(int id, String name, String email, String phone, String savedAddress) {
        super(id, name, email, phone);

        this.savedAddress = savedAddress;
    }

    @Override
    public String getRole() {
        return "Rider";
    }

    public String getAddress() {
        return savedAddress;
    }

    public void riderInfo() {
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Saved Address: " + getAddress());
    }

}
