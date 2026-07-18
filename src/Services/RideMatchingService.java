package Services;

import models.users.Driver;
import models.trip.RideRequest;
import java.util.ArrayList;

public class RideMatchingService {
    public Driver findDriver(ArrayList<Driver> drivers, RideRequest request) {
        for (Driver driver : drivers) {
            if (request.getVehicleCategory().equals(driver.getVehicle().getCategory())) {
                System.out.println("Driver Found!");
                driver.driverInfo();
                return driver;
            }

        }
        System.out.println("No Driver Found! ");
        return null;
    }
}
