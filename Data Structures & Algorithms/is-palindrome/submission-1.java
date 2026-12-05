class Solution {
    public boolean isPalindrome(String s) {
       int left = 0;
       int right = s.length() - 1;
        String v = s.toLowerCase().trim();
       while(left < right) {
        char u = v.charAt(left);
        char t = v.charAt(right);

        if(!Character.isLetterOrDigit(u) && !Character.isLetterOrDigit(t) ) {
            left++;
            right--;
            continue;
        }

        if(!Character.isLetterOrDigit(u)){
            left++;
            continue;
        } 
        if(!Character.isLetterOrDigit(t)) {
            right--;
            continue;
        }
       
       
        if(u != t){
             return false;
       }  else {
            left++;
            right--;
       }

       }
       return true;   
    }
}
