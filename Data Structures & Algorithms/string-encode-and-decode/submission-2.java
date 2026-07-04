class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs) {
            int n = s.length();
            sb.append(n).append('#').append(s);
        }
        System.out.println(sb.toString());
        return sb.toString();
    }

    public List<String> decode(String str) {
        int l = 0, n = str.length();
        List<String> strs = new ArrayList<>();

        for(int curr = 0; curr < n; curr++) {
            if(str.charAt(curr) == '#') {
                int len = Integer.parseInt(str.substring(l, curr));
                String word = str.substring(++curr, curr + len);
                strs.add(word);
                curr = curr + len;
                l = curr;
            }
        }

        return strs;
    }
}
