class Solution {
    public int[] twoSum(int[] nums, int target) {
        List<Pair> pairs = new ArrayList<>();

        for(int i = 0; i < nums.length; i++) {
            pairs.add(new Pair(nums[i], i));
        } 

        pairs.sort((a, b) -> Integer.compare(a.value, b.value));

        int left = 0;
        int right = pairs.size() - 1;

        while(left < right) {
        int sum = pairs.get(left).value + pairs.get(right).value;
        if(sum == target) {
            int a = pairs.get(left).originalIndex;
            int b = pairs.get(right).originalIndex;
            return new int[]{Math.min(a,b), Math.max(a,b)};
            } else if(sum > target) {
                right--;
            } else {
                left++;
            }
        } 

        return new int[]{}; 
        } 
    }


    class Pair  {
        int value;
        int originalIndex;

        public Pair(int value, int originalIndex) {
            this.value = value;
            this.originalIndex = originalIndex;
        } 
    }