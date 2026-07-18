package models.vehicles;

public abstract class Vehicle {
    private String id;
    private String plate;
    private int seats;
    private boolean is_available;
    private String model;
    private String color;

    Vehicle(String id, String plate, int seats, String model, String color) {
        this.id = id;
        this.plate = plate;
        this.seats = seats;
        this.model = model;
        this.color = color;
    }

    public int getSeats() {
        return seats;
    }

    public abstract String getCategory();

    public abstract double calculateFare(double km, int minutes);

}
