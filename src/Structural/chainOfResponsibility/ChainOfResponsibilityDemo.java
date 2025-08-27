package Structural.chainOfResponsibility;

public class ChainOfResponsibilityDemo {
    public static void main(String[] args) {
        // Create approvers
        Approver teamLead = new TeamLead();
        Approver manager = new Manager();
        Approver director = new Director();

        // Chain them
        teamLead.setNextApprover(manager);
        manager.setNextApprover(director);

        // Client requests
        teamLead.processRequest(500);    // Handled by TeamLead
        teamLead.processRequest(3000);   // Handled by Manager
        teamLead.processRequest(15000);  // Handled by Director
        teamLead.processRequest(50000);  // Requires board approval
    }
}
