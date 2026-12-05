class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> d1 = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            d1.put(nums[i], i);
        }

        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if(d1.containsKey(complement) && i != d1.get(complement)) return new int[]{i, d1.get(complement)};
        }
        return new int[]{};
    }
}
