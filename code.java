class Solution {
    public boolean[] kidsWithCandies(int[] candies, int extraCandies) {
        int n = candies.length;
        boolean[] result = new boolean[n];

        // Step 1: Find max candies
        int max = 0;
        for (int candy : candies) {
            if (candy > max) {
                max = candy;
            }
        }

        // Step 2: Check each kid
        for (int i = 0; i < n; i++) {
            result[i] = (candies[i] + extraCandies) >= max;
        }

        return result;
    }
}
