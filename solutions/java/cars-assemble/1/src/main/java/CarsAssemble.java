public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double cars = speed * 221;

        if (speed >= 5 && speed <= 8)
            cars -= (cars * 0.1);

        if (speed == 9)
            cars -= (cars * 0.2);

        if (speed == 10)
            cars -= (cars * 0.23);

        return cars;
    }

    public int workingItemsPerMinute(int speed) {
        return (int) Math.floor(productionRatePerHour(speed) / 60);
    }
}
