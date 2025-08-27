package Structural.templateMethod;

// Abstract class defining the template
abstract class Beverage {

    // Template method - defines the steps
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    // Common steps
    void boilWater() {
        System.out.println("Boiling water");
    }

    void pourInCup() {
        System.out.println("Pouring into cup");
    }

    // Steps subclasses must implement
    abstract void brew();
    abstract void addCondiments();
}
