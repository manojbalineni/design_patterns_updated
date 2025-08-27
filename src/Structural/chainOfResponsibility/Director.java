package Structural.chainOfResponsibility;

class Director extends Approver {
    @Override
    public void processRequest(int amount) {
        if (amount <= 20000) {
            System.out.println("Director approved amount: " + amount);
        } else {
            System.out.println("Amount " + amount + " requires board approval!");
        }
    }
}