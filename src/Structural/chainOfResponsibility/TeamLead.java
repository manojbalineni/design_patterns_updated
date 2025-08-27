package Structural.chainOfResponsibility;

class TeamLead extends Approver {
    @Override
    public void processRequest(int amount) {
        if (amount <= 1000) {
            System.out.println("TeamLead approved amount: " + amount);
        } else if (nextApprover != null) {
            nextApprover.processRequest(amount);
        }
    }
}