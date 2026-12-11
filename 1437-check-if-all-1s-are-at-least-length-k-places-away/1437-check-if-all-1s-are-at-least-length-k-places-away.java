class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int count = k;

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 1 && count < k) {
                return false;
            }
            
            if(nums[i] == 1) {
                count = 0;
            } else {
                count++;
            }
        }

        return true;    
    }
}