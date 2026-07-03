import java.util.Random;

public class NAROrainfall {

    public static void main(String[] args) {

        // (i) Generate 30 random daily rainfall readings between 0 and 60 mm
        Random rand = new Random();
        int[] rainfall = new int[30];

        System.out.println("===== NARO Namulonge Rainfall Monitor =====");
        System.out.println("Daily Rainfall Readings (mm):");
        System.out.println("-------------------------------------------");

        for (int day = 0; day < 30; day++) {
            rainfall[day] = rand.nextInt(61); // 0 to 60 mm
            System.out.println("Day " + (day + 1) + ": " + rainfall[day] + " mm");
        }

        // (ii) Compute total and average
        int total = 0;
        for (int day = 0; day < 30; day++) {
            total += rainfall[day];
        }
        double average = total / 30.0;

        System.out.println("-------------------------------------------");
        System.out.println("Total Monthly Rainfall : " + total + " mm");
        System.out.println("Average Daily Rainfall : " + average + " mm");

        // (iii) Count wet days (rainfall > 30 mm)
        int wetDays = 0;
        for (int day = 0; day < 30; day++) {
            if (rainfall[day] > 30) {
                wetDays++;
            }
        }
        System.out.println("Number of Wet Days     : " + wetDays + " days");

        // (iv) Classify the month using if-else-if
        String classification;
        if (total <= 300) {
            classification = "DRY - Warn farmers of possible dry spell!";
        } else if (total <= 600) {
            classification = "NORMAL - Season is progressing well.";
        } else {
            classification = "FLOOD RISK - Alert farmers immediately!";
        }

        System.out.println("-------------------------------------------");
        System.out.println("Month Classification   : " + classification);
        System.out.println("===========================================");
    }
}