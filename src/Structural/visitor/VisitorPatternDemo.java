package Structural.visitor;

public class VisitorPatternDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        Visitor areaVisitor = new AreaCalculator();
        Visitor perimeterVisitor = new PerimeterCalculator();

        System.out.println("Calculating Areas:");
        circle.accept(areaVisitor);
        rectangle.accept(areaVisitor);

        System.out.println("\nCalculating Perimeters:");
        circle.accept(perimeterVisitor);
        rectangle.accept(perimeterVisitor);
    }
}
