class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        int n = strs.size();

        for(int i = 0; i < n; i++) {
            encoded.append(strs.get(i).length()).append("#").append(strs.get(i));
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        int len = str.length();
        List<String> decoded = new ArrayList<>();
        int i = 0, start = 0;
        while(i < len) {
            if(str.charAt(i) == '#') {
                int sz = Integer.parseInt(str.substring(start, i));
                System.out.println(str.substring(i+1, i+sz+1));
                decoded.add(str.substring(i+1, i+sz+1));
                start = i + sz + 1;
                i = i + sz + 1;
            }
            i++;
        }
        return decoded;
    }
}
