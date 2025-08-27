package creational.builder;

public class Client {
    public static void main(String[] args) {
        HouseBuilder builder = new WoodenHouseBuilder();

        builder.buildWalls();
        builder.buildRoof();
        builder.buildDoors();
        builder.buildWindows();

        House house = builder.getHouse();
        System.out.println("House Built: " + house);
    }
}
