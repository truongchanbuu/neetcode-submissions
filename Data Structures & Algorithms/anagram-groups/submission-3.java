class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        List<List<String>> res = new ArrayList<>();
        for (String str : strs) {
            String signed = sign(str);
            map.computeIfAbsent(signed, k -> new ArrayList<String>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

    private String sign(String str) {
        char[] cs = str.toCharArray();
        Arrays.sort(cs);
        return String.valueOf(cs);
    }
}
