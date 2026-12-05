class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

         HashMap<Character,Integer> letter1 = new HashMap<>();
         HashMap<Character,Integer> letter2 = new HashMap<>();

         for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(letter1.containsKey(c)) {
                letter1.put(c, letter1.get(c) + 1);
            } else {
                letter1.put(c, 1);
            }

            char d = t.charAt(i);
            if(letter2.containsKey(d)) {
                letter2.put(d, letter2.get(d) + 1);
            } else {
                letter2.put(d, 1);
            }
         }

         for(Map.Entry<Character, Integer> entry : letter1.entrySet()) {
            if(!entry.getValue().equals(letter2.get(entry.getKey()))) return false;
         }
         return true;
    }
}
