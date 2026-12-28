class Solution {

    public String encode(List<String> strs) {
        if (strs.size() == 0) return "";
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length());
            sb.append("#");
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        
        int i = 0;
        while(i < str.length()) {
            int s = i;
            while(str.charAt(i) != '#') {
                i++;
            }
            int len = Integer.parseInt(str.substring(s,i));
            s=i+1;
            res.add(str.substring(s, s + len));
            i += len + 1;
        }

        return res;
    }
}
