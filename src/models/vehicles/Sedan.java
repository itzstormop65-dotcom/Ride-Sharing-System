package models.vehicles;

public class Sedan extends Vehicle {
    public Sedan(String id, String plate, int seats, String model, String color) {
        super(id, plate, seats, model, color);
    }

    @Override
    public String getCategory() {
        return "Sedan";
    }

    public double getBaseFare() {
        return 25;
    }

    @Override
    public double calculateFare(double km, int minutes) {
        return 25 + (km * 15) + (minutes * 2); // formula = base_price + (km * perkm rate)+ (minutes * permin rate)
    }

}
