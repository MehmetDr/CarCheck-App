package models;

public class Vehicle {
    private int id;
    private String licensePlate;
    private String chassisNumber;
    private String brand;
    private String model;
    private int year;
    private int mileage;
    private String lastMaintenanceDate;
    private int customerId; // Link to the owner

    public Vehicle(int id, String licensePlate, String chassisNumber, String brand, String model, int year, int mileage, String lastMaintenanceDate, int customerId) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.chassisNumber = chassisNumber;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
        this.lastMaintenanceDate = lastMaintenanceDate;
        this.customerId = customerId;
    }

    public Vehicle() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    public String getChassisNumber() { return chassisNumber; }
    public void setChassisNumber(String chassisNumber) { this.chassisNumber = chassisNumber; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public int getMileage() { return mileage; }
    public void setMileage(int mileage) { this.mileage = mileage; }
    public String getLastMaintenanceDate() { return lastMaintenanceDate; }
    public void setLastMaintenanceDate(String lastMaintenanceDate) { this.lastMaintenanceDate = lastMaintenanceDate; }
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
}
