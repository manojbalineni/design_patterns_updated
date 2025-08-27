package creational.prototype;

import java.util.Objects;

public class Circle implements Shape{

    private int radius;
    private String color;

    public Circle(int radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    @Override
    public Shape clone() {
        return new Circle(this.radius, this.color);
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle with radius: " + radius + " and color: " + color);
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Circle)) return false;
        Circle circle = (Circle) o;
        return radius == circle.radius && Objects.equals(color, circle.color);
    }
}
