class Solution {
    // 5#hello
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length()).append("#").append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int index = 0;
        while (index < str.length()) {
            int delimeter = index;
            while (str.charAt(delimeter) != '#') delimeter++;
            int len = Integer.parseInt(str.substring(index, delimeter));
            int start = delimeter + 1;
            int end = start + len;
            res.add(str.substring(start, end));
            index = end;
        }
        
        return res;
    }
}
