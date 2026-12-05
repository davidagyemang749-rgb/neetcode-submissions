class Solution {
    public int[] productExceptSelf(int[] nums) {
        //prefix and postfix soln
        int[] result = new int[nums.length];
        
        //prefix
        int prefix = 1;
        for(int i = 0; i < nums.length; i++) {
            result[i] = prefix;
            prefix *= nums[i];
        }

        //post fix
        int postfix = 1;
        for(int i = nums.length - 1; i >= 0; i--) {
            result[i] *= postfix;
            postfix *= nums[i];
        }

        return result;
    }
}  
