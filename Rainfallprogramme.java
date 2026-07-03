import java.util.Random;

public class RainfallMonitor {

    public static void main(String[] args) {

        final int DAYS = 30;
        double[] rainfall = new double[DAYS];
        Random rand = new Random();

        double total = 0;
        int wetDays = 0;

        // Generate 30 random rainfall readings
        for (int day = 0; day < DAYS; day++) {
            rainfall[day] = rand.nextDouble() * 60;
            total += rainfall[day];

            if (rainfall[day] > 30) {
                wetDays++;
            }
        }

        // Compute average rainfall
        double average = total / DAYS;

        // Display readings
        System.out.println("Daily Rainfall Readings (mm):");

        for (int day = 0; day < DAYS; day++) {
            System.out.printf("Day %2d: %.2f mm%n",
                    day + 1, rainfall[day]);
        }

        System.out.printf("%nTotal Monthly Rainfall: %.2f mm%n", total);
        System.out.printf("Average Daily Rainfall: %.2f mm%n", average);
        System.out.println("Number of Wet Days (>30 mm): " + wetDays);

        // Classify the month
        String classification;

        if (total <= 300) {
            classification = "Dry";
        } else if (total <= 600) {
            classification = "Normal";
        } else {
            classification = "Flood-risk";
        }

        System.out.println("Month Classification: " + classification);
    }
}