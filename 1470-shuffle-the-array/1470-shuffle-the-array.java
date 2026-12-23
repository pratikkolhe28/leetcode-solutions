class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[2*n];
        int j = 0;

        for(int i = 0; i < result.length; i+=2) {
            result[i] = nums[j];
            result[i+1] = nums[n+j];

            j++;
        }

        return result;
    }
}