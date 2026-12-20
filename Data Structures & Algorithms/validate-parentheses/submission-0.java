class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        HashMap<Character,Character> check = new HashMap<>();
        check.put(')', '(');
        check.put(']', '[');
        check.put('}', '{');

        for(int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if(!check.containsKey(current)) {
                stack.push(current);
            } else {
                if(stack.isEmpty()) return false;
                 
                if(stack.pop() == check.get(current)) {
                    
                } else {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
