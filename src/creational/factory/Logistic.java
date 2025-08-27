package creational.factory;

public abstract class Logistic {

    public abstract Transport createTransport();

    public void planDelivery(){
        Transport transport = createTransport();
        transport.deliver();
    }
}
