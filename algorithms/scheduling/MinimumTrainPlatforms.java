package algorithms.scheduling;

import java.util.Arrays;

public class MinimumTrainPlatforms {
    public static int minimumPlatforms(int[] arr, int[] dep) {
        if (arr.length != dep.length) {
            throw new IllegalArgumentException("Arrival and departure arrays must have the same length");
        }

        int[] sortedArrivals = arr.clone();
        int[] sortedDepartures = dep.clone();
        Arrays.sort(sortedArrivals);
        Arrays.sort(sortedDepartures);

        int arrivalIndex = 0;
        int departureIndex = 0;
        int platformsInUse = 0;
        int minimumPlatforms = 0;

        while (arrivalIndex < sortedArrivals.length) {
            // Equal arrival and departure times require an extra platform.
            if (sortedArrivals[arrivalIndex] <= sortedDepartures[departureIndex]) {
                platformsInUse++;
                minimumPlatforms = Math.max(minimumPlatforms, platformsInUse);
                arrivalIndex++;
            } else {
                platformsInUse--;
                departureIndex++;
            }
        }

        return minimumPlatforms;
    }

    public static void main(String[] args) {
        int[] arr = {900, 940, 950, 1100, 1500, 1800};
        int[] dep = {910, 1200, 1120, 1130, 1900, 2000};
        System.out.println(minimumPlatforms(arr, dep));
    }
}
