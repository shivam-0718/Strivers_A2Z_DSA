package step5.lec4;

import java.util.PriorityQueue;
import java.util.Queue;

/**
 * <h2>Minimize Max Distance to Gas Station</h2>
 * <p><b>Step 5 · Lecture 4: Binary Search on Answers (FAQ)</b></p>
 *
 * <p>Given a sorted array {@code arr} of size n, containing the integer positions of n gas
 * stations on the X-axis, and an integer {@code k}, place k new gas stations on the X-axis.</p>
 *
 * <ul>
 *   <li>New stations can be placed anywhere on the non-negative side of the X-axis,
 *       including non-integer positions.</li>
 *   <li>Let {@code dist} be the maximum distance between adjacent gas stations after
 *       adding the k new ones.</li>
 * </ul>
 *
 * <p>Find the minimum value of {@code dist}. The answer is accepted if it is within
 * 1e-6 of the true value.</p>
 */
public class Question6 {
    //brute-force solution
    /**
     * Brute force: place the k stations one by one, always in the section whose
     * current part length is the largest, as only that reduces the max distance.
     * A section of length diff with h new stations splits into (h + 1) equal parts
     * of length diff / (h + 1). Stations at the extreme ends never help.
     * TC: O(k * n) + O(n) → TLE on large inputs, SC: O(n - 1)
     */
    public double minimizeMaxDistanceGasStations(int[] arr, int k) {
        int n = arr.length;
        int[] howMany = new int[n - 1]; // array to store how many gas stations are placed in each section; howMany[i] = new stations placed between arr[i] and arr[i + 1]

        // place the k new stations one at a time
        for(int gasStations = 1; gasStations <= k; gasStations++) {
            double maxSection = -1;
            int maxIndex = -1;

            // find the section with the largest current part length
            for(int i = 0; i < n - 1; i++) {
                double diff = arr[i + 1] - arr[i];
                double sectionLength = diff / (double)(howMany[i] + 1); // h stations = h + 1 equal parts

                if(maxSection < sectionLength) {  // larger part found -> store its length and index
                    maxSection = sectionLength;
                    maxIndex = i;
                }
            }
            howMany[maxIndex]++; // insert current gas station into section
        }

        // all k stations are placed -> the answer is the largest section length left
        double maxAns = -1;
        for(int i = 0; i < n - 1; i++) {
            double diff = arr[i + 1] - arr[i];
            double sectionLength = diff / (double)(howMany[i] + 1);
            maxAns = Math.max(maxAns, sectionLength);
        }

        return maxAns;
    }

    // better solution - max heap approach
    /**
     * Better: same greedy as brute, but a max heap finds the largest section
     * instead of scanning all of them. Each entry is {current part length, section index},
     * so the top is always the next section to split.
     * TC: O(n log n + k log n), SC: O(n - 1)
     */
    public double minimizeMaxDistanceGasStation(int[] arr, int k) {
        int n = arr.length;
        int[] howMany = new int[n - 1]; // array to store how many gas stations are placed in each section; howMany[i] = new stations placed between arr[i] and arr[i + 1]
        Queue<double[]> queue = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0])); // max heap by part length; Max heap of double[]: [distance, sectionIndex]

        // no new stations yet -> each section's part length is its full gap
        for(int i = 0; i < n - 1; i++) {
            double distance = arr[i + 1] - arr[i];
            queue.offer(new double[]{distance, i});
        }

        // place the k new stations one at a time
        for(int gasStations = 1; gasStations <= k; gasStations++) {
            double[] top = queue.poll(); // section with the largest part
            int sectionIndex = (int) top[1];
            howMany[sectionIndex]++; // place the station there
            double initialDiff = arr[sectionIndex + 1] - arr[sectionIndex]; // original full gap
            double newDiff = initialDiff / (double)(howMany[sectionIndex] + 1); // h stations -> h + 1 equal parts
            queue.offer(new double[]{newDiff, sectionIndex}); // push back with the new length
        }
        return queue.peek()[0];  // the top is the largest part left → the minimized max distance
    }

    // optimal approach - binary search
    /**
     * Optimal: binary search on the distance, in the range [0, largest gap].
     * For a distance d, count the stations needed so that no part exceeds d.
     * Monotonic: a smaller d needs more stations.
     * The answer is a double, so stop when high - low <= 1e-6 and move
     * low / high to mid (no +1 / -1).
     * TC: O(n * log(maxGap / 1e-6)) + O(n), SC: O(1)
     */
    public double minimiseMaxDistance(int[] arr, int k) {
        double low = 0, high = maxDiff(arr); // with 0 new stations, the answer is the largest gap
        double diff = 1e-6; // allowed error

        while(high - low > diff) {
            double mid = (low + high) / 2.0; // max allowed distance between 2 gas stations
            int count = noOfGasStationsRequired(arr, mid);
            if(count > k) {
                low = mid;
            } else {
                high = mid;
            }
        }

        return high; // opposite polarity concept
    }

    // largest gap between adjacent existing stations
    private double maxDiff(int[] arr) {
        double maxDiff = 0;
        for(int i = 0; i < arr.length - 1; i++) {
            double diff = arr[i + 1] - arr[i];
            maxDiff = Math.max(maxDiff, diff);
        }
        return maxDiff;
    }

    private int noOfGasStationsRequired(int[] arr, double distance) {
        int count = 0;
        for(int i = 1; i < arr.length; i++) {
            int numberInBetween = (arr[i] - arr[i - 1]) / (int)distance; // stations needed in this gap
            if(((arr[i] - arr[i - 1]) / distance) == (distance * numberInBetween)) {
                numberInBetween--; // exact division → one station fewer (gap 4, distance 2 → 1 station, not 2)
            }
            count += numberInBetween;
        }
        return count;
    }
}
