package Behavioural.prototype;

public class ProxyPatternDemo {
    public static void main(String[] args) {
        Image image = new ProxyImage("large_photo.jpg");

        System.out.println("First display call:");
        image.display(); // Loads from disk, then displays

        System.out.println("\nSecond display call:");
        image.display(); // Directly displays, no loading
    }
}
