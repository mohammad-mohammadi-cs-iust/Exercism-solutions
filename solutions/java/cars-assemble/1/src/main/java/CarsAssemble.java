public class CarsAssemble {

    private static final int CARS_PRODUCED_PER_UNIT_SPEED_IN_AN_HOUR = 221;

    public double productionRatePerHour(int speed) {
        double successRate;
        if(speed < 5)
            successRate = 1;
        else if(speed < 9)
            successRate = 0.9;
        else if(speed == 9)
            successRate = 0.8;
        else
            successRate = 0.77;

        return CARS_PRODUCED_PER_UNIT_SPEED_IN_AN_HOUR * speed * successRate;
    }

    public int workingItemsPerMinute(int speed) {
        return (int)this.productionRatePerHour(speed) / 60;
    }
}
