package creational.factory;

public class SeaLogistics extends Logistic{
    @Override
    public Transport createTransport() {
        return new Ship();
    }
}
