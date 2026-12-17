package design.patterns.behavioural.chain.of.responsibility;

public class Manager extends Approver {
    @Override
    public void approve(int days) {
        if (days <= 5)
            System.out.println("Approved leave for days: " + days);
        else
            nextApprover.approve(days);
    }
}
