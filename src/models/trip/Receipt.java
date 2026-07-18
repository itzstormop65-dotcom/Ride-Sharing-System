package models.trip;

public class Receipt {
    private String id;
    private String tripId;
    private String riderName;
    private String driverName;
    private String pickup;
    private String dropoff;
    private double fare;

    public Receipt(Trip trip) {
        this.id = "REC--" + System.currentTimeMillis();
        this.tripId = trip.getId();
        this.riderName = trip.getRider().getName();
        this.driverName = trip.getDriver().getName();
        this.pickup = trip.getRequest().getPickup().getAddress();
        this.dropoff = trip.getRequest().getDropoff().getAddress();
        this.fare = trip.getFare();
    }

    public String getId() {
        return id;
    }
    public void PrintReceipt() {
        System.out.println("==================================== ");
        System.out.println("Receipt ID: " + id);
        System.out.println("Rider Name: " + riderName);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Pickup: " + pickup);
        System.out.println("dropoff: " + dropoff);
        System.out.println("Fare (RS): " + fare);
        System.out.println("==================================== ");

    }

}