public class JedliksToyCar {
    private int batteryRemaining = 100;
    private int distanceTravelled = 0;
    
    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public String distanceDisplay() {
        if (distanceTravelled == 0)
            return "Driven 0 meters";
        return "Driven " + String.valueOf(distanceTravelled) + " meters";
    }

    public String batteryDisplay() {
        if (batteryRemaining == 0)
            return "Battery empty";
        return "Battery at " + String.valueOf(batteryRemaining) + "%";
    }

    public void drive() {
        if (batteryRemaining > 0) {
            batteryRemaining -= 1;
            distanceTravelled += 20;
        }
    }
}
