public class Temperature_Controller extends Device {
    private int temperature;

    public Temperature_Controller(String id, boolean status, int temperature) {
        super(id, status);
        this.temperature = temperature;
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    public void displayInfo() {
        System.out.println("ID: " + getId() + "\nName: Temperature Controller\n" + "Temperature: " + temperature
                + "\nStatus: "
                + (getStatus() ? "On" : "Off"));
    }

    @Override
    public String toString() {
        return "Temperature_Controller [temperature=" + temperature + ", " + super.toString() + "]";
    }
}
