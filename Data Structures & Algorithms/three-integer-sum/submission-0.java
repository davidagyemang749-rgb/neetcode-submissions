class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
         Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        
        for(int i = 0; i < nums.length - 2; i++) {
            //skip duplicate fixed numbers
            if(i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
        int right = nums.length - 1;

            int fix = nums[i];


            while(left < right) {
                int sum = fix + nums[left] + nums[right];
                if(sum == 0) {
                    List<Integer> output = new ArrayList<>();
                    output.add(fix);
                    output.add(nums[left]);
                    output.add(nums[right]);
                    result.add(output);
                    left++;
                    right--;

            while(left < right && nums[left] == nums[left - 1]) left++;

            while(left < right && nums[right] == nums[right + 1]) right--;
            }else if(sum < 0) {
                    left++;
                } else {
                    right--;
                }
             }

                

            }
             return result;
        }
       
    }

