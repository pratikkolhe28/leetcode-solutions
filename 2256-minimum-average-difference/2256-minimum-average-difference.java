class Solution {
    public int minimumAverageDifference(int[] nums) {
        long minAvg = Long.MAX_VALUE;
        int minIdx = 0;
        long left = nums[0];
        long right = 0;

        for (int i = 1; i < nums.length; i++) {
            right += nums[i];
        }

        for (int j = 1; j < nums.length; j++) {
            long min = Math.abs((left / j) - (right / (nums.length - j)));

            if (min < minAvg) {
                minAvg = min;
                minIdx = j - 1;
            }

            left += nums[j];
            right -= nums[j];
        }

        long lastMin = left / nums.length;
        if (lastMin < minAvg) {
            minIdx = nums.length - 1;
        }

        return minIdx;
    }
}
