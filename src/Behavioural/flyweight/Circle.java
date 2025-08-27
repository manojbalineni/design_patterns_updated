package Behavioural.flyweight;

public class Circle implements Shape {
    private final String color; // intrinsic state

    public Circle(String color) {
        this.color = color;
    }

    @Override
    public void draw(int x, int y, int radius) {
        System.out.println("Drawing Circle [Color: " + color
                + ", x: " + x + ", y: " + y + ", radius: " + radius + "]");
    }
}
