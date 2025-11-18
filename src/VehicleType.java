public enum VehicleType {
    MINI("Mini", 10.0),      // ₹10 per km
    SEDAN("Sedan", 15.0),    // ₹15 per km
    SUV("SUV", 20.0);        // ₹20 per km
    
    private String name;
    private double ratePerKm;
    
    VehicleType(String name, double ratePerKm) {
        this.name = name;
        this.ratePerKm = ratePerKm;
    }
    
    public String getName() {
        return name;
    }
    
    public double getRatePerKm() {
        return ratePerKm;
    }
}