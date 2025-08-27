package creational.builder;

public interface HouseBuilder {
    void buildWalls();
    void buildRoof();
    void buildDoors();
    void buildWindows();
    void buildGarden();
    House getHouse();
}
