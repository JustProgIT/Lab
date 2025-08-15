public class Sprinkler extends Device {
    private int water_flow;
    private int spray_radius;

    public Sprinkler(String id, boolean status, int water_flow, int spray_radius) {
        super(id, status);
        this.water_flow = water_flow;
        this.spray_radius = spray_radius;
    }

    public void setWater_flow(int water_flow) {
        this.water_flow = water_flow;
    }

    public void setSpray_radius(int spray_radius) {
        this.spray_radius = spray_radius;
    }

    public int getWater_flow() {
        return water_flow;
    }

    public int getSpray_radius() {
        return spray_radius;
    }

    public void displayInfo() {
        System.out.println("ID: " + getId() + "\nName: Sprinkler\n" + "Water Flow: " + water_flow + "\nSpray Radius: "
                + spray_radius
                + "\nStatus: "
                + (getStatus() ? "On" : "Off"));
    }

    @Override
    public String toString() {
        return "Sprinkler [water_flow=" + water_flow + ", spray_radius=" + spray_radius + ", " + super.toString() + "]";
    }
}
