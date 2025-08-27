package creational.factory;

public class Client {
    public static void main(String[] args) {
        Logistic logistic;

        logistic = new SeaLogistics();
        logistic.planDelivery();

        logistic = new RoadLogistics();
        logistic.planDelivery();
    }

    /*
    * Transport is the common interface for all products.
    * Truck and Ship are concrete implementations.
    * Logistics defines the factory method createTransport().
    * RoadLogistics and SeaLogistics override the factory method to return specific product types.
    * The client code works with the abstract Logistics type and is decoupled from the actual product classes.
    * */
}
