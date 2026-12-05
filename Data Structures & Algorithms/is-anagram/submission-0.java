class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        ArrayList<Character> letter1 = new ArrayList<>();
        for(int i = 0; i < s.length(); i++) {
            letter1.add(s.charAt(i));
        }

        ArrayList<Character> letter2 = new ArrayList<>();
        for(int i = 0; i < t.length(); i++) {
             letter2.add(t.charAt(i));
          }

          Collections.sort(letter1);
          Collections.sort(letter2);

          for(int i = 0; i < letter1.size(); i++) {
            if(letter1.get(i) != letter2.get(i)) return false;
          }
          return true;
    }
}
