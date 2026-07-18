package models.vehicles;

public class SUV extends Vehicle {
    private double extraLuggageRate;

    public SUV(String id, String plate, int seats, double extraLuggageRate, String model, String color) {
        super(id, plate, seats, model, color);
        this.extraLuggageRate = extraLuggageRate;
    }

    @Override
    public String getCategory() {
        return "SUV";
    }

    public void setExtraLuggageRate(double extraLuggageRate) {
        this.extraLuggageRate = extraLuggageRate;

    }

    public double getBaseFare() {
        return 50;
    }

    @Override
    public double calculateFare(double km, int minutes) {
        return 50 + (km * 25) + (minutes * 3) + extraLuggageRate; // formula = base_price + (km * perkm rate)+ (minutes
                                                                  // * permin rate) + extra language rate
    }

}
