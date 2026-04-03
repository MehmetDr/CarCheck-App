package models;

public class CustomerVehicleDTO {
    private int vehicleId;
    private int customerId;
    private String customerName;
    private String customerPhone;
    private String licensePlate;
    private String brand;
    private String model;
    
    public CustomerVehicleDTO(int vehicleId, int customerId, String customerName, String customerPhone, String licensePlate, String brand, String model) {
        this.vehicleId = vehicleId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.model = model;
    }

    public int getVehicleId() { return vehicleId; }
    public int getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public String getCustomerPhone() { return customerPhone; }
    public String getLicensePlate() { return licensePlate; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
}
