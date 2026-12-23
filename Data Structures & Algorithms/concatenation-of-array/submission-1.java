class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] result = new int[nums.length * 2];

        for(int i = 0; i < nums.length; i++) {
            int indexConc = i + nums.length;
            result[i] = nums[i];
            result[indexConc] = nums[i];
            
        }

        return result;
    }
}