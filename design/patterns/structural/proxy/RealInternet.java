package design.patterns.structural.proxy;

public class RealInternet implements Internet {
    @Override
    public boolean open(String sitename) {
        System.out.println("Opening " + sitename);
        return true;
    }
}
