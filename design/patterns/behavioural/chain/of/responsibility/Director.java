package design.patterns.behavioural.chain.of.responsibility;

public class Director extends Approver {
    @Override
    public void approve(int days) {
        System.out.println("Approved leave for days: " + days);
    }
}
