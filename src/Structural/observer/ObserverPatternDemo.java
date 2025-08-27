package Structural.observer;

public class ObserverPatternDemo {
    public static void main(String[] args) {
        YouTubeChannel channel = new YouTubeChannel("CodeWithManoj");

        Observer s1 = new Subscriber("Alice");
        Observer s2 = new Subscriber("Bob");
        Observer s3 = new Subscriber("Charlie");

        channel.subscribe(s1);
        channel.subscribe(s2);
        channel.subscribe(s3);

        channel.uploadVideo("Observer Design Pattern in Java");

        channel.unsubscribe(s2); // Bob unsubscribes
        channel.uploadVideo("Strategy Design Pattern in Java");
    }
}
