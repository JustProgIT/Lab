public class App {
    public static void main(String[] args) throws Exception {
        Room_List roomList = new Room_List();

        Fruit_Plant plant1 = new Fruit_Plant("Mango", "Mangifera indica", "Moderate", "Full Sun", 5,
                "Tropical fruit with a sweet taste", "Summer");
        Fruit_Plant plant2 = new Fruit_Plant("Fern", "Pteridophyta", "Low", "Partial Shade", 3,
                "A green plant with feathery leaves", "Year-round");
        Flower_Plant plant3 = new Flower_Plant("Rose", "Rosa", "Moderate", "Full Sun", 4,
                "A beautiful flowering plant", "Spring");
        Flower_Plant plant4 = new Flower_Plant("Tulip", "Tulipa", "Moderate", "Full Sun", 3,
                "A bulbous spring-flowering plant", "Spring");

        Sprinkler device1 = new Sprinkler("S001", false, 30, 5);
        Sprinkler device2 = new Sprinkler("S002", false, 40, 3);
        Sun_Light_Controller device3 = new Sun_Light_Controller("L001", false, 30);
        Temperature_Controller device4 = new Temperature_Controller("T001", false, 25);

        Room room1 = new Room("Tropical Paradise", 60, 22, "Medium");
        Room room2 = new Room("Desert Oasis", 30, 30, "High");

        room1.addPlant(plant1);
        room1.addDevice(device3);
        room1.addDevice(device4);

        room2.addPlant(plant2);
        room2.addPlant(plant3);
        room2.addPlant(plant4);
        room2.addDevice(device1);
        room2.addDevice(device2);

        roomList.addRoom(room1);
        roomList.addRoom(room2);

        roomList.displayInfo();

        room1.displayInfo();

        plant1.displayInfo();
    }
}
