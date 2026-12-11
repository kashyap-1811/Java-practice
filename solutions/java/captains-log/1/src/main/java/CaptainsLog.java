import java.util.Random;

class CaptainsLog {

    private static final char[] PLANET_CLASSES = new char[]{'D', 'H', 'J', 'K', 'L', 'M', 'N', 'R', 'T', 'Y'};

    private Random random;

    CaptainsLog(Random random) {
        this.random = random;
    }

    char randomPlanetClass() {
        int upperBound = PLANET_CLASSES.length;
        int randomInt = random.nextInt(upperBound);
        return PLANET_CLASSES[randomInt];
    }

    String randomShipRegistryNumber() {
        int randomInt = 1000 + random.nextInt(9000);
        return "NCC-" + String.valueOf(randomInt);
    }

    double randomStardate() {
        return 41000 + 1000 * random.nextDouble();
    }
}
