import java.util.ArrayList;

public class Room_List {
    private ArrayList<Room> rooms;

    public Room_List() {
        rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void removeRoom(Room room) {
        rooms.remove(room);
    }

    public Room getRoom(int index) {
        return rooms.get(index);
    }

    public int getRoomCount() {
        return rooms.size();
    }

    public void displayInfo() {
        for (int i = 0; i < rooms.size(); i++) {
            System.out.println("Room " + rooms.get(i).getName() + "\nPlants: " + rooms.get(i).getNumberOfPlants() +
                    "\nDevices: " + rooms.get(i).getNumberOfDevices());
        }
    }

    @Override
    public String toString() {
        return "Room_List{" +
                "rooms=" + rooms +
                '}';
    }
}
