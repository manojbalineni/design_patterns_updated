package creational.builder;

public class WoodenHouseBuilder implements HouseBuilder {
    private House house = new House();

    public void buildWalls() { house.setWalls("Wooden Walls"); }
    public void buildRoof() { house.setRoof("Wooden Roof"); }
    public void buildDoors() { house.setDoors("Wooden Doors"); }
    public void buildWindows() { house.setWindows("Glass Windows"); }
    public void buildGarden() { house.setGarden("Small Garden"); }

    public House getHouse() { return house; }
}
