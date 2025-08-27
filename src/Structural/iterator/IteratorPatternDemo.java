package Structural.iterator;

public class IteratorPatternDemo {
    public static void main(String[] args) {
        NameCollection names = new NameCollection();
        Iterator<String> iterator = names.createIterator();

        while (iterator.hasNext()) {
            System.out.println("Name: " + iterator.next());
        }
    }
}