public class Car {
    private String licensePlate;
    private String ownerName;
    private String carModel;
    private long entryTime;
    
    public Car(String licensePlate, String ownerName, String carModel) {
        this.licensePlate = licensePlate;
        this.ownerName = ownerName;
        this.carModel = carModel;
        this.entryTime = System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getLicensePlate() {
        return licensePlate;
    }
    
    public String getOwnerName() {
        return ownerName;
    }
    
    public String getCarModel() {
        return carModel;
    }
    
    public long getEntryTime() {
        return entryTime;
    }
    
    @Override
    public String toString() {
        return String.format("Car[License: %s, Owner: %s, Model: %s]", 
                           licensePlate, ownerName, carModel);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Car car = (Car) obj;
        return licensePlate.equals(car.licensePlate);
    }
    
    @Override
    public int hashCode() {
        return licensePlate.hashCode();
    }
}
