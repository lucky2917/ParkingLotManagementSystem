public class ParkingSlot {
    private int slotNumber;
    private boolean isOccupied;
    private Car parkedCar;
    private long parkingStartTime;
    
    public ParkingSlot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.isOccupied = false;
        this.parkedCar = null;
    }
    
    public boolean parkCar(Car car) {
        if (!isOccupied) {
            this.parkedCar = car;
            this.isOccupied = true;
            this.parkingStartTime = System.currentTimeMillis();
            return true;
        }
        return false;
    }
    
    public Car removeCar() {
        if (isOccupied) {
            Car car = this.parkedCar;
            this.parkedCar = null;
            this.isOccupied = false;
            this.parkingStartTime = 0;
            return car;
        }
        return null;
    }
    
    public long getParkingDuration() {
        if (isOccupied) {
            return System.currentTimeMillis() - parkingStartTime;
        }
        return 0;
    }
    
    // Getters
    public int getSlotNumber() {
        return slotNumber;
    }
    
    public boolean isOccupied() {
        return isOccupied;
    }
    
    public Car getParkedCar() {
        return parkedCar;
    }
    
    @Override
    public String toString() {
        if (isOccupied) {
            return String.format("Slot %d: OCCUPIED - %s", slotNumber, parkedCar);
        }
        return String.format("Slot %d: AVAILABLE", slotNumber);
    }
}
