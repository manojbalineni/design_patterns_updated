package creational.abstractFactory;

public class Application {

    private Shape2D shape2D;
    private Shape3D shape3D;

    public Application(ShapeFactory factory) {
        shape2D = factory.create2DShape();
        shape3D = factory.create3DShape();
    }

    public void render() {
        shape2D.draw2D();
        shape3D.draw3D();
    }

    public static void main(String[] args) {
        // Using CircleShapeFactory (Circle + Sphere)
        ShapeFactory factory = new CircleShapeFactory();
        Application app = new Application(factory);
        app.render();

        System.out.println("-------------------");

        // Using RectangleShapeFactory (Rectangle + Cube)
        ShapeFactory factory2 = new RectangleShapeFactory();
        Application app2 = new Application(factory2);
        app2.render();
    }

}
