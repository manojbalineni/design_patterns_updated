package creational.abstractFactory;

class RectangleShapeFactory implements ShapeFactory {
    public Shape2D create2DShape() {
        return new Rectangle();
    }

    public Shape3D create3DShape() {
        return new Cubiod();
    }
}