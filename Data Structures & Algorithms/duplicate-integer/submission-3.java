class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> test = new HashSet<>();

        for(int i = 0; i < nums.length; i++) {
            test.add(nums[i]);
        }

        if(test.size() < nums.length) {
            return true;
        } else {
            return false;
        }
    }
}