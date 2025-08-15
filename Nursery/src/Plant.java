public class Plant {
    private String name;
    private String scientific_name;
    private String water_requirements;
    private String sun_requirements;
    private int moisture_level;
    private String description;

    public Plant(String name, String scientific_name, String water_requirements, String sun_requirements,
            int moisture_level, String description) {
        this.name = name;
        this.scientific_name = scientific_name;
        this.water_requirements = water_requirements;
        this.sun_requirements = sun_requirements;
        this.moisture_level = moisture_level;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getScientificName() {
        return scientific_name;
    }

    public void setScientificName(String scientific_name) {
        this.scientific_name = scientific_name;
    }

    public String getWaterRequirements() {
        return water_requirements;
    }

    public void setWaterRequirements(String water_requirements) {
        this.water_requirements = water_requirements;
    }

    public String getSunRequirements() {
        return sun_requirements;
    }

    public void setSunRequirements(String sun_requirements) {
        this.sun_requirements = sun_requirements;
    }

    public int getMoistureLevel() {
        return moisture_level;
    }

    public void setMoistureLevel(int moisture_level) {
        this.moisture_level = moisture_level;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Plant [name=" + name + ", scientific_name=" + scientific_name
                + ", water_requirements=" + water_requirements + ", sun_requirements=" + sun_requirements
                + ", moisture_level=" + moisture_level + ", description=" + description + "]";
    }
}
