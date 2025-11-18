import java.util.ArrayList;
import java.util.List;

public class Driver {
    private String driverId;
    private String name;
    private String phone;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private boolean isAvailable;
    private double currentLatitude;
    private double currentLongitude;
    private List<Ride> rideHistory;
    private double totalEarnings;
    private double rating;
    private int totalRides;
    
    public Driver(String name, String phone, String vehicleNumber, 
                 VehicleType vehicleType, double lat, double lon) {
        this.driverId = "D" + System.currentTimeMillis();
        this.name = name;
        this.phone = phone;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.currentLatitude = lat;
        this.currentLongitude = lon;
        this.isAvailable = true;
        this.rideHistory = new ArrayList<>();
        this.totalEarnings = 0.0;
        this.rating = 5.0;
        this.totalRides = 0;
    }
    
    public double calculateDistance(double lat, double lon) {
        // Simple distance calculation
        double latDiff = Math.abs(currentLatitude - lat);
        double lonDiff = Math.abs(currentLongitude - lon);
        return Math.sqrt(latDiff * latDiff + lonDiff * lonDiff) * 111; // Convert to km
    }
    
    public void addRide(Ride ride) {
        rideHistory.add(ride);
        totalRides++;
    }
    
    public void addEarnings(double amount) {
        totalEarnings += amount;
    }
    
    public void updateRating(double newRating) {
        rating = ((rating * totalRides) + newRating) / (totalRides + 1);
    }
    
    // Getters and Setters
    public String getDriverId() { return driverId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getVehicleNumber() { return vehicleNumber; }
    public VehicleType getVehicleType() { return vehicleType; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    public List<Ride> getRideHistory() { return rideHistory; }
    public double getTotalEarnings() { return totalEarnings; }
    public double getRating() { return rating; }
    public int getTotalRides() { return totalRides; }
    public double getCurrentLatitude() { return currentLatitude; }
    public double getCurrentLongitude() { return currentLongitude; }
}