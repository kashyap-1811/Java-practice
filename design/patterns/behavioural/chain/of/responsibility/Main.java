package design.patterns.behavioural.chain.of.responsibility;

public class Main {
    public static void main(String[] args) {
        Approver lead = new TeamLead();
        Approver manager = new Manager();
        Approver director = new Director();

        lead.setNextApprover(manager);       // Team Lead -> Manager -> Director
        manager.setNextApprover(director);

        lead.approve(2);
        lead.approve(4);
        lead.approve(100);
    }
}
