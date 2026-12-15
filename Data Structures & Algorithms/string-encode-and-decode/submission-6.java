
class Solution {

    public String encode(List<String> strs) {
        java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();

        for(String s: strs) {
            byte[] bytes = s.getBytes(java.nio.charset.StandardCharsets.UTF_8);

            int num = bytes.length;

            //Write length using 4 bytes
            output.write((num >>> 24) & 255);
            output.write((num >>> 16) & 255);
            output.write((num >>> 8) & 255);
            output.write(num & 255);

            //Write actual String bytes
            output.write(bytes, 0, bytes.length);
        } 

        return Base64.getEncoder().encodeToString(output.toByteArray());
    }

    public List<String> decode(String str) {
        byte[] bytes = Base64.getDecoder().decode(str);
        List<String> result = new ArrayList<>();

        int i = 0;
        while(i < bytes.length) {
            int num = ((bytes[i] & 255) << 24) | ((bytes[i + 1] &    255) << 16) | ((bytes[i + 2] & 255) << 8) | (bytes[i + 3] & 255);

            i += 4;

            String word = new String(bytes, i, num, java.nio.charset.StandardCharsets.UTF_8);
            result.add(word);

            i += num;
        }

        return result;
    }
}
