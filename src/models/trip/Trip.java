package models.trip;

import models.users.Driver;
import models.users.Rider;

public class Trip {
    private String id;
    private Driver driver;
    private Rider rider;
    private RideRequest request;
    private String status;
    private long startTime;
    private long endTime;
    private double fare;

    public Trip(Driver driver, Rider rider, RideRequest request) {
        this.id = "Trip-- "+ System.currentTimeMillis();
        this.driver = driver;
        this.rider = rider;
        this.request = request;
        this.status = "MATCHED";
    
    }
    
    public String getId() {
        return id;
    }

    public Driver getDriver() {
        return driver;
    }

    public Rider getRider() {
        return rider;
    }

    public String getStatus() {
        return status;
    }

    public double getFare() {
        return fare;
    }
    public RideRequest getRequest(){
        return request;
    }

    public void start(){
        startTime = System.currentTimeMillis();
        status= "In Progress";
    }
    public void end() {
        endTime = System.currentTimeMillis();
        double total_km = request.getPickup().distanceTo(request.getDropoff());
        long diffMillis = endTime - startTime;
        int minutes = (int)(diffMillis /1000 /60);

        this.fare = driver.getVehicle().calculateFare(total_km, minutes);

        status = "Completed";
        

    }

}
