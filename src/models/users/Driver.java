package models.users;

import models.vehicles.Vehicle;
import models.trip.RideRequest;
import models.trip.*;

public class Driver extends User {
    private Vehicle vehicle;
    private double earning;
    private boolean is_online;

    public Driver(int id, String name, String email, String phone, double earning, Vehicle vehicle, boolean is_online) {
        super(id, name, email, phone);

        this.vehicle = vehicle;
        this.earning = earning;
        this.is_online = is_online;
    }

    public void setOnline(boolean status) {
        this.is_online = status;
    }

    public boolean is_Online() {
        return is_online;
    }

    @Override
    public String getRole() {
        return "Driver";
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public double getEarning() {
        return earning;
    }

    public void driverInfo() {
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Vehicle: " + getVehicle().getCategory());
        System.out.println("Earning: " + getEarning());
    }

}
