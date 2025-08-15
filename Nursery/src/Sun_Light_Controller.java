public class Sun_Light_Controller extends Device {
    private int light_intensity;

    public Sun_Light_Controller(String id, boolean status, int light_intensity) {
        super(id, status);
        this.light_intensity = light_intensity;
    }

    public int getLight_intensity() {
        return light_intensity;
    }

    public void setLight_intensity(int light_intensity) {
        this.light_intensity = light_intensity;
    }

    public void displayInfo() {
        System.out.println("ID: " + getId() + "\nName: Sun light Controller\n" + "Light Intensity: " + light_intensity
                + "\nStatus: "
                + (getStatus() ? "On" : "Off"));
    }

    @Override
    public String toString() {
        return "Sun_Light_Controller [light_intensity=" + light_intensity + ", " + super.toString() + "]";
    }
}
