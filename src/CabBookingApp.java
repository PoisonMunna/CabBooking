import java.util.Scanner;

public class CabBookingApp {
    private static CabBookingSystem system;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        system = new CabBookingSystem();
        scanner = new Scanner(System.in);
        
        showWelcome();
        
        while (true) {
            if (system.getCurrentRider() == null && system.getCurrentDriver() == null) {
                showMainMenu();
            } else if (system.getCurrentRider() != null) {
                showRiderMenu();
            } else {
                showDriverMenu();
            }
        }
    }
    
    private static void showWelcome() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                                                    ║");
        System.out.println("║              CAB BOOKING SYSTEM                    ║");
        System.out.println("║                                                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }
    
    private static void showMainMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                  MAIN MENU                         ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("1. I'm a Rider");
        System.out.println("2. I'm a Driver");
        System.out.println("3. Exit");
        System.out.print("\nChoose option: ");
        
        int choice = getInt();
        
        switch (choice) {
            case 1:
                riderLoginOrRegister();
                break;
            case 2:
                driverLoginOrRegister();
                break;
            case 3:
                System.out.println("\nThank you! Goodbye!");
                System.exit(0);
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void riderLoginOrRegister() {
        System.out.println("\n1. Login");
        System.out.println("2. Register");
        System.out.print("Choose: ");
        
        int choice = getInt();
        
        if (choice == 1) {
            System.out.print("\nEnter phone number: ");
            String phone = scanner.nextLine();
            system.loginRider(phone);
        } else if (choice == 2) {
            System.out.print("\nEnter name: ");
            String name = scanner.nextLine();
            System.out.print("Enter phone: ");
            String phone = scanner.nextLine();
            system.registerRider(name, phone);
        }
    }
    
    private static void driverLoginOrRegister() {
        System.out.println("\n1. Login");
        System.out.println("2. Register");
        System.out.print("Choose: ");
        
        int choice = getInt();
        
        if (choice == 1) {
            System.out.print("\nEnter phone number: ");
            String phone = scanner.nextLine();
            system.loginDriver(phone);
        } else if (choice == 2) {
            System.out.print("\nEnter name: ");
            String name = scanner.nextLine();
            System.out.print("Enter phone: ");
            String phone = scanner.nextLine();
            System.out.print("Enter vehicle number: ");
            String vehicleNumber = scanner.nextLine();
            
            System.out.println("\nSelect vehicle type:");
            System.out.println("1. Mini (₹10/km)");
            System.out.println("2. Sedan (₹15/km)");
            System.out.println("3. SUV (₹20/km)");
            System.out.print("Choose: ");
            int typeChoice = getInt();
            
            VehicleType type = VehicleType.MINI;
            if (typeChoice == 2) type = VehicleType.SEDAN;
            else if (typeChoice == 3) type = VehicleType.SUV;
            
            // Simple location (can use random)
            double lat = 19.0760 + (Math.random() * 0.05);
            double lon = 72.8777 + (Math.random() * 0.05);
            
            system.registerDriver(name, phone, vehicleNumber, type, lat, lon);
        }
    }
    
    private static void showRiderMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                RIDER MENU                          ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("1. Book a Ride");
        System.out.println("2. My Profile");
        System.out.println("3. Add Money to Wallet");
        System.out.println("4. Check Available Drivers");
        System.out.println("5. Logout");
        System.out.print("\nChoose option: ");
        
        int choice = getInt();
        
        switch (choice) {
            case 1:
                bookRide();
                break;
            case 2:
                system.showRiderStats();
                break;
            case 3:
                addMoney();
                break;
            case 4:
                system.showAvailableDrivers();
                break;
            case 5:
                system.logout();
                System.out.println("Logged out!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void showDriverMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                DRIVER MENU                         ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("1. My Profile");
        System.out.println("2. Toggle Availability");
        System.out.println("3. Logout");
        System.out.print("\nChoose option: ");
        
        int choice = getInt();
        
        switch (choice) {
            case 1:
                system.showDriverStats();
                break;
            case 2:
                Driver d = system.getCurrentDriver();
                d.setAvailable(!d.isAvailable());
                System.out.println("Status: " + 
                    (d.isAvailable() ? " Available" : " Offline"));
                break;
            case 3:
                system.logout();
                System.out.println(" Logged out!");
                break;
            default:
                System.out.println(" Invalid choice!");
        }
    }
    
    private static void bookRide() {
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("             BOOK YOUR RIDE  ");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        System.out.print("\nPickup location: ");
        String pickup = scanner.nextLine();
        double pickupLat = 19.0760 + (Math.random() * 0.01);
        double pickupLon = 72.8777 + (Math.random() * 0.01);
        
        System.out.print("Drop location: ");
        String drop = scanner.nextLine();
        double dropLat = 19.1160 + (Math.random() * 0.02);
        double dropLon = 72.9077 + (Math.random() * 0.02);
        
        System.out.println("\nSelect vehicle type:");
        System.out.println("1.Mini   - ₹10/km (Economy)");
        System.out.println("2.Sedan  - ₹15/km (Comfort)");
        System.out.println("3.SUV    - ₹20/km (Premium)");
        System.out.print("Choose: ");
        int typeChoice = getInt();
        
        VehicleType type = VehicleType.MINI;
        if (typeChoice == 2) type = VehicleType.SEDAN;
        else if (typeChoice == 3) type = VehicleType.SUV;
        
        Ride ride = system.bookRide(pickup, pickupLat, pickupLon, 
                                   drop, dropLat, dropLon, type);
        
        if (ride != null) {
            System.out.println("\nPress Enter to complete ride...");
            scanner.nextLine();
            
            System.out.println("\nSelect payment method:");
            System.out.println("1. Cash");
            System.out.println("2. Wallet");
            System.out.print("Choose: ");
            int payChoice = getInt();
            
            system.completeRide(ride, payChoice == 1);
            
            if (ride.getStatus() == RideStatus.COMPLETED) {
                System.out.print("\nRate your driver (1-5): ");
                int rating = getInt();
                system.rateDriver(ride, Math.min(Math.max(rating, 1), 5));
            }
        }
    }
    
    private static void addMoney() {
        System.out.print("\nEnter amount to add: ₹");
        double amount = getDouble();
        
        if (amount > 0) {
            system.getCurrentRider().addMoney(amount);
            System.out.println("Rs" + String.format("%.2f", amount) + 
                " added successfully!");
            System.out.println("New Balance: Rs" + 
                String.format("%.2f", system.getCurrentRider().getWalletBalance()));
        } else {
            System.out.println("Invalid amount!");
        }
    }
    
    private static int getInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Invalid! Enter a number: ");
            }
        }
    }
    
    private static double getDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Invalid! Enter a number: ");
            }
        }
    }
}