package creational.factory;

public class Ship implements Transport{
    @Override
    public void deliver() {
        System.out.println("Delivering by the ship in a sea ....");
    }
}
