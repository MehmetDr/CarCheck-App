package models;

public class ReplacedPart {
    private int id;
    private int vehicleId;
    private int partId;
    private String replacementDate;
    private int mechanicId;
    private int companyId;
    private String notes;
    private double price;
    private double laborCost;

    public ReplacedPart(int id, int vehicleId, int partId, String replacementDate, int mechanicId, int companyId, String notes, double price, double laborCost) {
        this.id = id;
        this.vehicleId = vehicleId;
        this.partId = partId;
        this.replacementDate = replacementDate;
        this.mechanicId = mechanicId;
        this.companyId = companyId;
        this.notes = notes;
        this.price = price;
        this.laborCost = laborCost;
    }

    public ReplacedPart() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getVehicleId() { return vehicleId; }
    public void setVehicleId(int vehicleId) { this.vehicleId = vehicleId; }
    public int getPartId() { return partId; }
    public void setPartId(int partId) { this.partId = partId; }
    public String getReplacementDate() { return replacementDate; }
    public void setReplacementDate(String replacementDate) { this.replacementDate = replacementDate; }
    public int getMechanicId() { return mechanicId; }
    public void setMechanicId(int mechanicId) { this.mechanicId = mechanicId; }
    public int getCompanyId() { return companyId; }
    public void setCompanyId(int companyId) { this.companyId = companyId; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getLaborCost() { return laborCost; }
    public void setLaborCost(double laborCost) { this.laborCost = laborCost; }
}
