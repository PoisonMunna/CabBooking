import java.util.ArrayList;
import java.util.List;

public class Rider {
    private String riderId;
    private String name;
    private String phone;
    private double walletBalance;
    private List<Ride> rideHistory;
    private double rating;
    private int totalRides;
    
    public Rider(String name, String phone) {
        this.riderId = "R" + System.currentTimeMillis();
        this.name = name;
        this.phone = phone;
        this.walletBalance = 100.0; // Welcome bonus
        this.rideHistory = new ArrayList<>();
        this.rating = 5.0;
        this.totalRides = 0;
    }
    
    public void addMoney(double amount) {
        walletBalance += amount;
    }
    
    public boolean deductMoney(double amount) {
        if (walletBalance >= amount) {
            walletBalance -= amount;
            return true;
        }
        return false;
    }
    
    public void addRide(Ride ride) {
        rideHistory.add(ride);
        totalRides++;
    }
    
    public void updateRating(double newRating) {
        rating = ((rating * totalRides) + newRating) / (totalRides + 1);
    }
    
    // Getters
    public String getRiderId() { return riderId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public double getWalletBalance() { return walletBalance; }
    public List<Ride> getRideHistory() { return rideHistory; }
    public double getRating() { return rating; }
    public int getTotalRides() { return totalRides; }
}