class Solution {
    public int[] topKFrequent(int[] nums, int k) {
      HashMap<Integer, Integer> map = new HashMap<>();

      for(int n : nums) {
        map.put(n, map.getOrDefault(n, 0) + 1);
      }

      List<Integer>[] buckets = new ArrayList[nums.length + 1];

      for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
        int num = entry.getKey();
        int freq = entry.getValue();

     if(buckets[freq] == null) {
        buckets[freq] = new ArrayList<>();
            } 
            buckets[freq].add(num);
      }

        int[] result = new int[k];
        int count = 0;
      for(int i = buckets.length - 1; i >= 0; i--) {
        if(buckets[i] != null) {
            for(int num : buckets[i]) {
               if(k != 0) {
            result[count] = num;
            count++;
            k--;
        }  
            }
        }
      }
      return result;
    }
}
