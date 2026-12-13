class Solution {

    public String encode(List<String> strs) {
        if(strs.isEmpty()) return "";

        StringBuilder builder = new StringBuilder();
        for(String st : strs) {
            builder.append(st.length()).append("#").append(st);
        }

        return builder.toString();
        
    }

    public List<String> decode(String str) {
        if(str.length() == 0) return new ArrayList<>();

        List<String> result = new ArrayList<>();

        int i = 0;

        while( i < str.length()) {
            int num = 0;

            while(str.charAt(i) != '#') {
                num = num * 10 + (str.charAt(i) - '0');
                i++;
            }
            i++;

            String word = str.substring(i, i + num);
            result.add(word);

            i += num;
        }

        return result;
    }
}
