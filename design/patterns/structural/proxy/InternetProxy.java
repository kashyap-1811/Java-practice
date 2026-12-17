package design.patterns.structural.proxy;

import java.util.ArrayList;
import java.util.List;

public class InternetProxy implements Internet {
    private final Internet internet = new RealInternet();
    private final List<String> blockedSites = new ArrayList<>(List.of("games.com", "insta.com"));

    @Override
    public boolean open(String sitename) {
        if (blockedSites.contains(sitename)) {
            System.out.println("Site is blocked");
            return false;
        }
        return internet.open(sitename);
    }
}
