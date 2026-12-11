class NeedForSpeed {
    int distanceTravelled = 0;
    int batteryRemaining = 100;
    
    int speed;
    int batteryDrain;
    
    NeedForSpeed(int speed, int batteryDrain) {
        this.speed = speed;
        this.batteryDrain = batteryDrain;
    }

    public boolean batteryDrained() {
        return batteryRemaining < batteryDrain;
    }

    public int distanceDriven() {
        return distanceTravelled;
    }

    public void drive() {
        if (batteryRemaining >= batteryDrain) {
            batteryRemaining -= batteryDrain;
            distanceTravelled += speed;
        }
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(50, 4);
    }
}

class RaceTrack {
    private int distance;
    
    RaceTrack(int distance) {
        this.distance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        int drivesNeeded = (int) Math.ceil(((double) distance) / car.speed);

        return car.batteryRemaining >= drivesNeeded * car.batteryDrain;
    }
}
