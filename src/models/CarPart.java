package models;

public class CarPart {
    private int id;
    private String name;
    private String featuresDescription;

    public CarPart(int id, String name, String featuresDescription) {
        this.id = id;
        this.name = name;
        this.featuresDescription = featuresDescription;
    }

    public CarPart() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getFeaturesDescription() { return featuresDescription; }
    public void setFeaturesDescription(String featuresDescription) { this.featuresDescription = featuresDescription; }
}
