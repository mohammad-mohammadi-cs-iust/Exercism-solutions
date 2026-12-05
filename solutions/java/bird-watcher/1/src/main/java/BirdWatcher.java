import java.util.Arrays;

class BirdWatcher {
    private final int[] birdsPerDay;
    private static final int[] lastWeekCounts = {0, 2, 5, 3, 7, 8, 4,};

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        return lastWeekCounts;
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
         birdsPerDay[birdsPerDay.length - 1] += 1;
    }

    public boolean hasDayWithoutBirds() {
        for(int birds : birdsPerDay) {
            if(birds == 0)
                return true;
        }

        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int count = 0;
        for(int i = 0; i < numberOfDays && i < 7; ++i) {
            count += birdsPerDay[i];
        }

        return count;
    }

    public int getBusyDays() {
        int busyDays = 0;
        for (int birds : birdsPerDay) {
            if(birds >= 5)
                ++busyDays;
        }

        return busyDays;
    }
}
