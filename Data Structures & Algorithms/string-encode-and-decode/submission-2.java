class Solution {

    public String encode(List<String> strs) {
        if(strs.isEmpty()) return "";

        ArrayList<Integer> sizes = new ArrayList<>();
        StringBuilder builder = new StringBuilder();
        for(String st : strs) {
            sizes.add(st.length());
            builder.append(st.length()).append("#").append(st);
        }

        return builder.toString();
    }

    public List<String> decode(String str) {
        if(str.length() == 0) return new ArrayList<>();

        List<String> res = new ArrayList<>();

       int i = 0;

       while(i < str.length()) {
        int delimiter = str.indexOf('#', i);
        String s = str.substring(i, delimiter);
            int a = Integer.parseInt(s);
            i = delimiter + 1;
           String word = str.substring(i, i + a);
            res.add(word);

            i += a;
       }

       return res;
    }
}
