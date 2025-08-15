public class Fruit_Plant extends Plant {
    private String harvest_season;

    public Fruit_Plant(String name, String scientific_name, String water_requirements, String sun_requirements,
            int moisture_level, String description, String harvest_season) {
        super(name, scientific_name, water_requirements, sun_requirements, moisture_level, description);
        this.harvest_season = harvest_season;
    }

    public void displayInfo() {
        System.out.println("Plant name: " + getName() + "\nScientific name: " + getScientificName() +
                "\nWater requirements: " + getWaterRequirements() + "\nSun requirements: " + getSunRequirements() +
                "\nMoisture level: " + getMoistureLevel() + "\nDescription: " + getDescription() +
                "\nHarvest season: " + harvest_season);
    }

    @Override
    public String toString() {
        return super.toString() + ", harvest_season='" + harvest_season + '\'' + "]";
    }
}
