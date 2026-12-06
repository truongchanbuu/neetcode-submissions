class Solution {
    // 5#hello
    public String encode(List<String> strs) {
        return strs.stream()
            .map(str -> str.length() + "#" + str)
            .collect(Collectors.joining());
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
