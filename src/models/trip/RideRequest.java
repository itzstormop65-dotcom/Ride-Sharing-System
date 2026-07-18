package models.trip;

import models.users.Rider;
import models.users.Driver;
import models.trip.Location;

public class RideRequest {
    private String id;
    private Rider ride;
    private Location pickup;
    private Location dropoff;
    private String vehicleCategory;
    private String status = "REQUESTED";

    public RideRequest(Rider ride, Location pickup, Location dropoff, String vehicleCategory) {
        this.id = "REQ --" + System.currentTimeMillis();
        this.ride = ride;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.vehicleCategory = vehicleCategory;
    }

    public void match() {
        this.status = "MATCHED";
    }

    public void cancel() {
        this.status = "CANCELLED";
    }

    public String getID() {
        return id;
    }

    public Rider getRide() {
        return ride;
    }

    public Location getPickup() {
        return pickup;
    }

    public Location getDropoff() {
        return dropoff;
    }

    public String getVehicleCategory() {
        return vehicleCategory;
    }

    public String getStatus() {
        return status;
    }

}