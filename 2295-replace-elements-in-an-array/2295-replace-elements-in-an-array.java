class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for(int[] op : operations) {
            int key = op[0];
            int val = op[1];

            if(map.containsKey(key)) {
                int index = map.get(key);
                nums[index] = val;

                map.remove(key);
                map.put(val, index);
            }
        }

        return nums;
    }
}
