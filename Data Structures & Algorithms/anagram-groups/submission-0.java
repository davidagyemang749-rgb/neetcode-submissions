class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> a = new ArrayList<>();
        boolean[] visited = new boolean[strs.length];
        
        for(int i = 0; i < strs.length; i++) {
            if(visited[i]) continue;
            List<String> b = new ArrayList<>();
            b.add(strs[i]);
            visited[i] = true;

            for(int j = 0; j < strs.length; j++) {
                if(!visited[j] && isAnagram(strs[i],strs[j])) {
                    b.add(strs[j]);
                    visited[j] = true;
                }
            }
           a.add(b);
        }
        
        return a;
    }


    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        int[] count = new int[26];
        for(int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for(int c : count) {
            if(c != 0) return false;
        }
        return true;
    }
}
