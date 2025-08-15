import java.util.ArrayList;

public class Room {
    private static String roomID;
    private String name;
    private int humidity_level;
    private int temperature;
    private String light_intensity;
    private ArrayList<Plant> plants_available;
    private ArrayList<Device> devices_available;

    public Room(String name, int humidity_level, int temperature, String light_intensity) {
        this.roomID = getNewId();
        this.name = name;
        this.humidity_level = humidity_level;
        this.temperature = temperature;
        this.light_intensity = light_intensity;
        this.plants_available = new ArrayList<>();
        this.devices_available = new ArrayList<>();
    }

    public static String getRoomID() {
        return roomID;
    }

    public static void setRoomID(String roomID) {
        Room.roomID = roomID;
    }

    public String getName() {
        return name;
    }

    public int getHumidity_level() {
        return humidity_level;
    }

    public void setHumidity_level(int humidity_level) {
        this.humidity_level = humidity_level;
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    public String getLight_intensity() {
        return light_intensity;
    }

    public void setLight_intensity(String light_intensity) {
        this.light_intensity = light_intensity;
    }

    public void addPlant(Plant plant) {
        plants_available.add(plant);
    }

    public void addDevice(Device device) {
        devices_available.add(device);
    }

    private String getNewId() {
        return "RoomIDError";
    }

    public int getNumberOfPlants() {
        return plants_available.size();
    }

    public int getNumberOfDevices() {
        return devices_available.size();
    }

    public void displayInfo() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomID='" + roomID + '\'' +
                ", name='" + name + '\'' +
                ", humidity_level=" + humidity_level +
                ", temperature=" + temperature +
                ", light_intensity='" + light_intensity + '\'' +
                ", plants_available=" + plants_available +
                ", devices_available=" + devices_available +
                '}';
    }
}