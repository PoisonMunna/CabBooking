import java.util.*;

public class CabBookingSystem {
    // Data Structures
    private HashMap<String, Rider> riders;           // Quick lookup by ID
    private HashMap<String, Driver> drivers;         // Quick lookup by ID
    private ArrayList<Ride> allRides;                // All rides history
    private ArrayList<Driver> availableDrivers;      // Currently available drivers
    
    private Rider currentRider;
    private Driver currentDriver;
    
    public CabBookingSystem() {
        riders = new HashMap<>();
        drivers = new HashMap<>();
        allRides = new ArrayList<>();
        availableDrivers = new ArrayList<>();
        
        loadSampleDrivers();
    }
    
    // Load some sample drivers
    private void loadSampleDrivers() {
        Driver d1 = new Driver("Rajesh Kumar", "9876543210", "MH01AB1234", 
                              VehicleType.MINI, 19.0760, 72.8777);
        Driver d2 = new Driver("Amit Sharma", "9876543211", "MH01CD5678", 
                              VehicleType.SEDAN, 19.0800, 72.8800);
        Driver d3 = new Driver("Vikram Singh", "9876543212", "MH01EF9012", 
                              VehicleType.SUV, 19.0900, 72.8900);
        Driver d4 = new Driver("Suresh Patel", "9876543213", "MH01GH3456", 
                              VehicleType.MINI, 19.0750, 72.8750);
        Driver d5 = new Driver("Anil Verma", "9876543214", "MH01IJ7890", 
                              VehicleType.SEDAN, 19.0850, 72.8850);
        
        drivers.put(d1.getDriverId(), d1);
        drivers.put(d2.getDriverId(), d2);
        drivers.put(d3.getDriverId(), d3);
        drivers.put(d4.getDriverId(), d4);
        drivers.put(d5.getDriverId(), d5);
        
        availableDrivers.add(d1);
        availableDrivers.add(d2);
        availableDrivers.add(d3);
        availableDrivers.add(d4);
        availableDrivers.add(d5);
        
        System.out.println(" " + drivers.size() + " drivers loaded!");
    }
    
    // ==================== RIDER FUNCTIONS ====================
    
    public void registerRider(String name, String phone) {
        // Check if phone already exists
        for (Rider r : riders.values()) {
            if (r.getPhone().equals(phone)) {
                System.out.println(" Phone number already registered!");
                return;
            }
        }
        
        Rider rider = new Rider(name, phone);
        riders.put(rider.getRiderId(), rider);
        currentRider = rider;
        
        System.out.println("\n Rider registered successfully!");
        System.out.println(" Welcome bonus: Rs100 added to wallet!");
        System.out.println("Welcome, " + name + "!");
    }
    
    public boolean loginRider(String phone) {
        for (Rider r : riders.values()) {
            if (r.getPhone().equals(phone)) {
                currentRider = r;
                System.out.println(" Login successful! Welcome back, " + r.getName());
                return true;
            }
        }
        System.out.println(" Rider not found!");
        return false;
    }
    
    // ==================== DRIVER FUNCTIONS ====================
    
    public void registerDriver(String name, String phone, String vehicleNumber, 
                              VehicleType vehicleType, double lat, double lon) {
        // Check if phone already exists
        for (Driver d : drivers.values()) {
            if (d.getPhone().equals(phone)) {
                System.out.println(" Phone number already registered!");
                return;
            }
        }
        
        Driver driver = new Driver(name, phone, vehicleNumber, vehicleType, lat, lon);
        drivers.put(driver.getDriverId(), driver);
        availableDrivers.add(driver);
        currentDriver = driver;
        
        System.out.println("\n Driver registered successfully!");
        System.out.println("Welcome, " + name + "!");
    }
    
    public boolean loginDriver(String phone) {
        for (Driver d : drivers.values()) {
            if (d.getPhone().equals(phone)) {
                currentDriver = d;
                System.out.println(" Login successful! Welcome back, " + d.getName());
                return true;
            }
        }
        System.out.println(" Driver not found!");
        return false;
    }
    
    // ==================== BOOKING FUNCTIONS ====================
    
    public Ride bookRide(String pickupLocation, double pickupLat, double pickupLon,
                        String dropLocation, double dropLat, double dropLon,
                        VehicleType vehicleType) {
        if (currentRider == null) {
            System.out.println(" Please login as rider first!");
            return null;
        }
        
        // Create ride
        Ride ride = new Ride(currentRider, pickupLocation, pickupLat, pickupLon,
                           dropLocation, dropLat, dropLon, vehicleType);
        
        System.out.println("\n Estimated Fare: Rs" + String.format("%.2f", ride.getFare()));
        System.out.println(" Distance: " + String.format("%.2f", ride.getDistance()) + " km");
        
        // Find nearest available driver using PriorityQueue
        Driver nearestDriver = findNearestDriver(pickupLat, pickupLon, vehicleType);
        
        if (nearestDriver == null) {
            System.out.println(" No " + vehicleType.getName() + " available right now!");
            return null;
        }
        
        // Assign driver to ride
        ride.assignDriver(nearestDriver);
        nearestDriver.setAvailable(false);
        availableDrivers.remove(nearestDriver);
        
        allRides.add(ride);
        
        System.out.println("\n Ride booked successfully!");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println(" Driver: " + nearestDriver.getName());
        System.out.println(" Phone: " + nearestDriver.getPhone());
        System.out.println(" Vehicle: " + vehicleType.getName() + " - " + nearestDriver.getVehicleNumber());
        System.out.println(" Rating: " + String.format("%.1f", nearestDriver.getRating()) + 
                          " (" + nearestDriver.getTotalRides() + " trips)");
        System.out.println(" Driver is " + String.format("%.2f", 
            nearestDriver.calculateDistance(pickupLat, pickupLon)) + " km away");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        return ride;
    }
    
    // Find nearest driver using PriorityQueue (Min Heap)
    private Driver findNearestDriver(double lat, double lon, VehicleType vehicleType) {
        // PriorityQueue automatically keeps minimum distance at top
        PriorityQueue<DriverWithDistance> queue = new PriorityQueue<>(
            (d1, d2) -> Double.compare(d1.distance, d2.distance)
        );
        
        // Add all available drivers of requested type
        for (Driver driver : availableDrivers) {
            if (driver.getVehicleType() == vehicleType) {
                double distance = driver.calculateDistance(lat, lon);
                if (distance <= 10.0) { // Within 10 km
                    queue.offer(new DriverWithDistance(driver, distance));
                }
            }
        }
        
        // Get the nearest one
        if (!queue.isEmpty()) {
            return queue.poll().driver;
        }
        
        return null;
    }
    
    // Helper class for PriorityQueue
    private class DriverWithDistance {
        Driver driver;
        double distance;
        
        DriverWithDistance(Driver driver, double distance) {
            this.driver = driver;
            this.distance = distance;
        }
    }
    
    // ==================== PAYMENT & COMPLETION ====================
    
    public void completeRide(Ride ride, boolean payByCash) {
        if (ride == null || ride.getStatus() != RideStatus.ACCEPTED) {
            System.out.println(" Invalid ride!");
            return;
        }
        
        double fare = ride.getFare();
        boolean paymentSuccess = false;
        
        if (payByCash) {
            System.out.println("\n Cash Payment: Rs" + String.format("%.2f", fare));
            paymentSuccess = true;
        } else {
            // Pay from wallet
            if (currentRider.deductMoney(fare)) {
                System.out.println("\n Wallet Payment: Rs" + String.format("%.2f", fare));
                System.out.println("Remaining Balance: Rs" + 
                    String.format("%.2f", currentRider.getWalletBalance()));
                paymentSuccess = true;
            } else {
                System.out.println(" Insufficient wallet balance!");
                System.out.println("Current Balance: Rs" + 
                    String.format("%.2f", currentRider.getWalletBalance()));
                return;
            }
        }
        
        if (paymentSuccess) {
            // Complete ride
            ride.completeRide();
            
            // Update driver
            Driver driver = ride.getDriver();
            driver.addEarnings(fare * 0.8); // Driver gets 80%
            driver.addRide(ride);
            driver.setAvailable(true);
            availableDrivers.add(driver);
            
            // Update rider
            currentRider.addRide(ride);
            
            System.out.println("\n Ride completed successfully!");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println(" RIDE SUMMARY");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println("From: " + ride.getPickupLocation());
            System.out.println("To: " + ride.getDropLocation());
            System.out.println("Distance: " + String.format("%.2f", ride.getDistance()) + " km");
            System.out.println("Vehicle: " + ride.getVehicleType().getName());
            System.out.println("Fare: Rs" + String.format("%.2f", fare));
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        }
    }
    
    // ==================== RATING ====================
    
    public void rateDriver(Ride ride, int stars) {
        if (ride.getStatus() != RideStatus.COMPLETED) {
            System.out.println(" Can only rate completed rides!");
            return;
        }
        
        ride.getDriver().updateRating(stars);
        System.out.println(" Thank you for rating! " + stars);
    }
    
    public void rateRider(Ride ride, int stars) {
        if (ride.getStatus() != RideStatus.COMPLETED) {
            System.out.println(" Can only rate completed rides!");
            return;
        }
        
        ride.getRider().updateRating(stars);
        System.out.println(" Rider rated successfully! " + stars);
    }
    
    // ==================== STATISTICS ====================
    
    public void showRiderStats() {
        if (currentRider == null) {
            System.out.println(" Please login first!");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║             RIDER PROFILE                          ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("Name: " + currentRider.getName());
        System.out.println("Phone: " + currentRider.getPhone());
        System.out.println("Rating:  " + String.format("%.1f", currentRider.getRating()));
        System.out.println("Wallet Balance: Rs" + 
            String.format("%.2f", currentRider.getWalletBalance()));
        System.out.println("Total Rides: " + currentRider.getTotalRides());
        
        if (currentRider.getTotalRides() > 0) {
            System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println(" Recent Rides:");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            
            List<Ride> rides = currentRider.getRideHistory();
            int count = Math.min(5, rides.size());
            
            for (int i = rides.size() - 1; i >= rides.size() - count; i--) {
                Ride r = rides.get(i);
                System.out.printf("%d. %s → %s | Rs%.2f | %s%n",
                    rides.size() - i,
                    r.getPickupLocation(),
                    r.getDropLocation(),
                    r.getFare(),
                    r.getVehicleType().getName());
            }
        }
        System.out.println("════════════════════════════════════════════════════");
    }
    
    public void showDriverStats() {
        if (currentDriver == null) {
            System.out.println(" Please login as driver first!");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║             DRIVER PROFILE                         ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("Name: " + currentDriver.getName());
        System.out.println("Phone: " + currentDriver.getPhone());
        System.out.println("Vehicle: " + currentDriver.getVehicleType().getName() + 
                          " - " + currentDriver.getVehicleNumber());
        System.out.println("Rating:  " + String.format("%.1f", currentDriver.getRating()));
        System.out.println("Status: " + (currentDriver.isAvailable() ? 
            " Available" : " Busy"));
        System.out.println("Total Earnings: Rs" + 
            String.format("%.2f", currentDriver.getTotalEarnings()));
        System.out.println("Total Rides: " + currentDriver.getTotalRides());
        System.out.println("════════════════════════════════════════════════════");
    }
    
    public void showAvailableDrivers() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║             AVAILABLE DRIVERS                      ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        
        int miniCount = 0, sedanCount = 0, suvCount = 0;
        
        for (Driver d : availableDrivers) {
            if (d.getVehicleType() == VehicleType.MINI) miniCount++;
            else if (d.getVehicleType() == VehicleType.SEDAN) sedanCount++;
            else if (d.getVehicleType() == VehicleType.SUV) suvCount++;
        }
        
        System.out.println(" Mini (Economy):  " + miniCount + " available");
        System.out.println(" Sedan (Comfort): " + sedanCount + " available");
        System.out.println(" SUV (Premium):   " + suvCount + " available");
        System.out.println("════════════════════════════════════════════════════");
    }
    
    // Getters
    public Rider getCurrentRider() { return currentRider; }
    public Driver getCurrentDriver() { return currentDriver; }
    public void logout() { 
        currentRider = null; 
        currentDriver = null;
    }
}