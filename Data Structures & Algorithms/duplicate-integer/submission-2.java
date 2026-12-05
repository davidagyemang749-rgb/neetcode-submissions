class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> num1 = new HashSet<>();
        
        for(int i = 0; i < nums.length; i++) {
            num1.add(nums[i]);
        }

        if(num1.size() == nums.length) {
            return false;
        } else {
            return true;
        }
    }
}