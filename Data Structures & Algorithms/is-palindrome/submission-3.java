class Solution {
    public boolean isPalindrome(String s) {
       int left = 0;
       int right = s.length() - 1;
        
       while(left < right) {
        char u = s.charAt(left);
        char t = s.charAt(right);

        

        if(!Character.isLetterOrDigit(u)){
            left++;
            continue;
        } 
        if(!Character.isLetterOrDigit(t)) {
            right--;
            continue;
        }
       
       
        if(Character.toLowerCase(u) != Character.toLowerCase(t)){
             return false;
       }  else {
            left++;
            right--;
       }

       }
       return true;   
    }
}
