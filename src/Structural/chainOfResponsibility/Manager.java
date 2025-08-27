package Structural.chainOfResponsibility;

class Manager extends Approver {
    @Override
    public void processRequest(int amount) {
        if (amount <= 5000) {
            System.out.println("Manager approved amount: " + amount);
        } else if (nextApprover != null) {
            nextApprover.processRequest(amount);
        }
    }
}