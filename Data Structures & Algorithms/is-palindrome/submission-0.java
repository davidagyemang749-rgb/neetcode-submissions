class Solution {
    public boolean isPalindrome(String s) {
        String u = s.toLowerCase().trim();
        
        if(u.length() <= 1) return true;

        if(!Character.isLetterOrDigit(u.charAt(0))) return          isPalindrome(u.substring(1));

        if(!Character.isLetterOrDigit(u.charAt(u.length() - 1))) return
        isPalindrome(u.substring(0, u.length() - 1));

        if(u.charAt(0) != u.charAt(u.length() - 1)) return false;

        String t = u.substring(1, u.length() - 1);
        return isPalindrome(t);
        }
        
    }
    

