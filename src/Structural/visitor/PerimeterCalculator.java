package Structural.visitor;

class PerimeterCalculator implements Visitor {
    @Override
    public void visit(Circle circle) {
        double perimeter = 2 * Math.PI * circle.radius;
        System.out.println("Perimeter of Circle: " + perimeter);
    }

    @Override
    public void visit(Rectangle rectangle) {
        double perimeter = 2 * (rectangle.length + rectangle.width);
        System.out.println("Perimeter of Rectangle: " + perimeter);
    }
}