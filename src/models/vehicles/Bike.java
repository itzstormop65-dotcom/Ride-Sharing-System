package models.vehicles;

public class Bike extends Vehicle {

    public Bike(String id, String plate, int seats, String model, String color) {
        super(id, plate, seats, model, color);
    }

    @Override
    public String getCategory() {
        return "Bike";
    }

    @Override
    public double calculateFare(double km, int minutes) {
        return 10 + (km * 25) + (minutes * 3); // formula = base_price + (km * perkm rate)+ (minutes * permin rate)
    }

    public double getBaseFare() {
        return 15;
    }
}
