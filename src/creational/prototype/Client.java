package creational.prototype;

public class Client {
    public static void main(String[] args) {
        Circle originalCircle = new Circle(10, "Red");
        Circle clonedCircle = (Circle) originalCircle.clone();

        Rectangle originalRectangle = new Rectangle(20, 30, "Blue");
        Rectangle clonedRectangle = (Rectangle) originalRectangle.clone();
        originalCircle.draw();
        clonedCircle.draw();

        originalRectangle.draw();
        clonedRectangle.draw();

        System.out.println("originalCircle == clonedCircle? " + (originalCircle == clonedCircle));
        System.out.println("originalRectangle == clonedRectangle? " + (originalRectangle == clonedRectangle));

        System.out.println("originalCircle.equals(clonedCircle)? " + originalCircle.equals(clonedCircle));
        System.out.println("originalRectangle.equals(clonedRectangle)? " + originalRectangle.equals(clonedRectangle));


    }
}
