import java.util.Arrays;

class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));

        int totalUnits = 0;
        for (int[] box : boxTypes) {
            if (truckSize == 0) {
                break;
            }
            int boxesToTake = Math.min(truckSize, box[0]);
            totalUnits += boxesToTake * box[1];
            truckSize -= boxesToTake;
        }

        return totalUnits;
    }
}