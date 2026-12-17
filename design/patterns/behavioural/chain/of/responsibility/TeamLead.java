package design.patterns.behavioural.chain.of.responsibility;

public class TeamLead extends Approver {
    @Override
    public void approve(int days) {
        if (days <= 2)
            System.out.println("Approved leave for days: " + days);
        else
            nextApprover.approve(days);
    }
}
