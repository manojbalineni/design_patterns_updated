package creational.abstractFactory;

class CircleShapeFactory implements ShapeFactory {
    public Shape2D create2DShape() {
        return new Circle();
    }

    public Shape3D create3DShape() {
        return new Sphere();
    }
}
