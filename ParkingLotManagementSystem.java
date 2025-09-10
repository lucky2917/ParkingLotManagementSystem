import java.util.Scanner;

public class ParkingLotManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the total number of parking slots: ");
        int totalSlots = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        ParkingLot parkingLot = new ParkingLot(totalSlots);
        
        System.out.println("\n🚗 Welcome to Smart Parking Lot Management System!");
        
        while (true) {
            displayMenu();
            
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    parkCar(scanner, parkingLot);
                    break;
                case 2:
                    removeCar(scanner, parkingLot);
                    break;
                case 3:
                    parkingLot.displayParkingStatus();
                    break;
                case 4:
                    parkingLot.displayParkedCars();
                    break;
                case 5:
                    findCar(scanner, parkingLot);
                    break;
                case 6:
                    displayLotStatistics(parkingLot);
                    break;
                case 7:
                    System.out.println("👋 Thank you for using Parking Lot Management System!");
                    scanner.close();
                    return;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         PARKING LOT MANAGEMENT MENU");
        System.out.println("=".repeat(50));
        System.out.println("1. 🅿️  Park a Car");
        System.out.println("2. 🚗 Remove a Car");
        System.out.println("3. 📊 Display Parking Status");
        System.out.println("4. 📋 Display Parked Cars");
        System.out.println("5. 🔍 Find a Car");
        System.out.println("6. 📈 Lot Statistics");
        System.out.println("7. 🚪 Exit");
        System.out.println("=".repeat(50));
    }
    
    private static void parkCar(Scanner scanner, ParkingLot parkingLot) {
        System.out.println("\n--- PARK A CAR ---");
        
        System.out.print("Enter license plate: ");
        String licensePlate = scanner.nextLine().trim().toUpperCase();
        
        System.out.print("Enter owner name: ");
        String ownerName = scanner.nextLine().trim();
        
        System.out.print("Enter car model: ");
        String carModel = scanner.nextLine().trim();
        
        if (licensePlate.isEmpty() || ownerName.isEmpty() || carModel.isEmpty()) {
            System.out.println("❌ All fields are required!");
            return;
        }
        
        Car car = new Car(licensePlate, ownerName, carModel);
        int slotNumber = parkingLot.parkCar(car);
        
        if (slotNumber != -1) {
            System.out.println("🎉 Car parked successfully!");
            System.out.println("📍 Assigned Slot: " + slotNumber);
        }
    }
    
    private static void removeCar(Scanner scanner, ParkingLot parkingLot) {
        System.out.println("\n--- REMOVE A CAR ---");
        
        System.out.print("Enter license plate: ");
        String licensePlate = scanner.nextLine().trim().toUpperCase();
        
        if (licensePlate.isEmpty()) {
            System.out.println("❌ License plate is required!");
            return;
        }
        
        Car removedCar = parkingLot.removeCar(licensePlate);
        
        if (removedCar != null) {
            System.out.println("🎉 Car removed successfully!");
        }
    }
    
    private static void findCar(Scanner scanner, ParkingLot parkingLot) {
        System.out.println("\n--- FIND A CAR ---");
        
        System.out.print("Enter license plate: ");
        String licensePlate = scanner.nextLine().trim().toUpperCase();
        
        if (licensePlate.isEmpty()) {
            System.out.println("❌ License plate is required!");
            return;
        }
        
        int slotNumber = parkingLot.findCar(licensePlate);
        
        if (slotNumber != -1) {
            System.out.println("✅ Car found in slot " + slotNumber);
        } else {
            System.out.println("❌ Car not found in the parking lot!");
        }
    }
    
    private static void displayLotStatistics(ParkingLot parkingLot) {
        System.out.println("\n📊 PARKING LOT STATISTICS");
        System.out.println("=".repeat(40));
        System.out.println("🚗 Occupied Slots: " + parkingLot.getOccupiedSlotsCount());
        System.out.println("🅿️  Available Slots: " + parkingLot.getAvailableSlotsCount());
        System.out.println("📍 Next Available Slot: " + 
                          (parkingLot.getNearestAvailableSlot() == -1 ? "None" : parkingLot.getNearestAvailableSlot()));
        System.out.println("🔴 Lot Full: " + (parkingLot.isFull() ? "Yes" : "No"));
        System.out.println("🟢 Lot Empty: " + (parkingLot.isEmpty() ? "Yes" : "No"));
        System.out.println("=".repeat(40));
    }
}
