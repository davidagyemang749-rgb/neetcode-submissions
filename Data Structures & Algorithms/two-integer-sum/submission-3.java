class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> pt1 = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            pt1.put(nums[i], i);
        }

        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if(pt1.containsKey(complement) && i != pt1.get(complement)) return new int[]{i,   pt1.get(complement)};
        }

        return new int[]{};
    }
}
