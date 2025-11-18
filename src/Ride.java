import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ride {
    private String rideId;
    private Rider rider;
    private Driver driver;
    private String pickupLocation;
    private String dropLocation;
    private double pickupLat;
    private double pickupLon;
    private double dropLat;
    private double dropLon;
    private VehicleType vehicleType;
    private RideStatus status;
    private double distance;
    private double fare;
    private LocalDateTime bookingTime;
    private LocalDateTime completionTime;
    
    public Ride(Rider rider, String pickupLocation, double pickupLat, double pickupLon,
               String dropLocation, double dropLat, double dropLon, VehicleType vehicleType) {
        this.rideId = "RIDE" + System.currentTimeMillis();
        this.rider = rider;
        this.pickupLocation = pickupLocation;
        this.pickupLat = pickupLat;
        this.pickupLon = pickupLon;
        this.dropLocation = dropLocation;
        this.dropLat = dropLat;
        this.dropLon = dropLon;
        this.vehicleType = vehicleType;
        this.status = RideStatus.REQUESTED;
        this.bookingTime = LocalDateTime.now();
        
        // Calculate distance
        double latDiff = Math.abs(dropLat - pickupLat);
        double lonDiff = Math.abs(dropLon - pickupLon);
        this.distance = Math.sqrt(latDiff * latDiff + lonDiff * lonDiff) * 111; // km
        
        // Calculate fare
        this.fare = 30 + (distance * vehicleType.getRatePerKm()); // ₹30 base fare
    }
    
    public void assignDriver(Driver driver) {
        this.driver = driver;
        this.status = RideStatus.ACCEPTED;
    }
    
    public void completeRide() {
        this.status = RideStatus.COMPLETED;
        this.completionTime = LocalDateTime.now();
    }
    
    public void cancelRide() {
        this.status = RideStatus.CANCELLED;
    }
    
    // Getters
    public String getRideId() { return rideId; }
    public Rider getRider() { return rider; }
    public Driver getDriver() { return driver; }
    public String getPickupLocation() { return pickupLocation; }
    public String getDropLocation() { return dropLocation; }
    public double getPickupLat() { return pickupLat; }
    public double getPickupLon() { return pickupLon; }
    public VehicleType getVehicleType() { return vehicleType; }
    public RideStatus getStatus() { return status; }
    public double getDistance() { return distance; }
    public double getFare() { return fare; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public LocalDateTime getCompletionTime() { return completionTime; }
}