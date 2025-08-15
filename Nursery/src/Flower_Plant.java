public class Flower_Plant extends Plant {
    private String bloom_period;

    public Flower_Plant(String name, String scientific_name, String water_requirements, String sun_requirements,
            int moisture_level, String description, String bloom_period) {
        super(name, scientific_name, water_requirements, sun_requirements, moisture_level, description);
        this.bloom_period = bloom_period;
    }

    public void displayInfo() {
        System.out.println("Plant name: " + getName() + "\nScientific name: " + getScientificName() +
                "\nWater requirements: " + getWaterRequirements() + "\nSun requirements: " + getSunRequirements() +
                "\nMoisture level: " + getMoistureLevel() + "\nDescription: " + getDescription() +
                "\nBloom period: " + bloom_period);
    }

    @Override
    public String toString() {
        return super.toString() + ", bloom_period='" + bloom_period + '\'' + "]";
    }
}