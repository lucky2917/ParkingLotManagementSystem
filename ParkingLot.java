import java.util.*;

public class ParkingLot {
    private final int totalSlots;
    private final ParkingSlot[] slots;
    private final Map<String, Integer> carToSlotMap;
    private final PriorityQueue<Integer> availableSlots;
    
    public ParkingLot(int totalSlots) {
        this.totalSlots = totalSlots;
        this.slots = new ParkingSlot[totalSlots];
        this.carToSlotMap = new HashMap<>();
        this.availableSlots = new PriorityQueue<>();
        
        // Initialize all parking slots
        for (int i = 0; i < totalSlots; i++) {
            slots[i] = new ParkingSlot(i + 1);
            availableSlots.offer(i + 1); // Add to available slots (1-indexed)
        }
    }
    
    public int parkCar(Car car) {
        if (availableSlots.isEmpty()) {
            System.out.println("❌ Parking lot is full! Cannot park car: " + car.getLicensePlate());
            return -1;
        }
        
        if (carToSlotMap.containsKey(car.getLicensePlate())) {
            System.out.println("❌ Car " + car.getLicensePlate() + " is already parked!");
            return -1;
        }
        
        int nearestSlot = availableSlots.poll(); // Get the nearest available slot
        int slotIndex = nearestSlot - 1; // Convert to 0-indexed
        
        if (slots[slotIndex].parkCar(car)) {
            carToSlotMap.put(car.getLicensePlate(), nearestSlot);
            System.out.println("✅ Car " + car.getLicensePlate() + " parked successfully in slot " + nearestSlot);
            return nearestSlot;
        }
        
        return -1;
    }
    
    public Car removeCar(String licensePlate) {
        if (!carToSlotMap.containsKey(licensePlate)) {
            System.out.println("❌ Car " + licensePlate + " is not parked in this lot!");
            return null;
        }
        
        int slotNumber = carToSlotMap.get(licensePlate);
        int slotIndex = slotNumber - 1; // Convert to 0-indexed
        
        Car removedCar = slots[slotIndex].removeCar();
        if (removedCar != null) {
            carToSlotMap.remove(licensePlate);
            availableSlots.offer(slotNumber); // Make slot available again
            
            long duration = slots[slotIndex].getParkingDuration();
            System.out.println("✅ Car " + licensePlate + " removed from slot " + slotNumber);
            System.out.println("⏰ Parking duration: " + formatDuration(duration));
            return removedCar;
        }
        
        return null;
    }
    
    public void displayParkingStatus() {
        System.out.println("\n🏢 PARKING LOT STATUS");
        System.out.println("=".repeat(50));
        System.out.printf("Total Slots: %d | Occupied: %d | Available: %d\n", 
                         totalSlots, getOccupiedSlotsCount(), getAvailableSlotsCount());
        System.out.println("=".repeat(50));
        
        for (ParkingSlot slot : slots) {
            System.out.println(slot);
        }
        System.out.println();
    }
    
    public int findCar(String licensePlate) {
        return carToSlotMap.getOrDefault(licensePlate, -1);
    }
    
    public void displayParkedCars() {
        System.out.println("\n🚗 PARKED CARS INFORMATION");
        System.out.println("=".repeat(70));
        
        if (carToSlotMap.isEmpty()) {
            System.out.println("No cars currently parked.");
            return;
        }
        
        System.out.printf("%-10s %-15s %-20s %-15s %-15s\n", 
                         "Slot", "License", "Owner", "Model", "Duration");
        System.out.println("-".repeat(70));
        
        for (Map.Entry<String, Integer> entry : carToSlotMap.entrySet()) {
            int slotNumber = entry.getValue();
            int slotIndex = slotNumber - 1;
            Car car = slots[slotIndex].getParkedCar();
            long duration = slots[slotIndex].getParkingDuration();
            
            System.out.printf("%-10d %-15s %-20s %-15s %-15s\n",
                             slotNumber, 
                             car.getLicensePlate(),
                             car.getOwnerName(),
                             car.getCarModel(),
                             formatDuration(duration));
        }
        System.out.println();
    }
    
    public int getNearestAvailableSlot() {
        return availableSlots.isEmpty() ? -1 : availableSlots.peek();
    }
    
    public boolean isFull() {
        return availableSlots.isEmpty();
    }
    
    public boolean isEmpty() {
        return carToSlotMap.isEmpty();
    }
    
    public int getOccupiedSlotsCount() {
        return carToSlotMap.size();
    }
    
    public int getAvailableSlotsCount() {
        return availableSlots.size();
    }
    
    private String formatDuration(long durationMs) {
        long seconds = durationMs / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        
        if (hours > 0) {
            return String.format("%dh %dm %ds", hours, minutes % 60, seconds % 60);
        } else if (minutes > 0) {
            return String.format("%dm %ds", minutes, seconds % 60);
        } else {
            return String.format("%ds", seconds);
        }
    }
}
