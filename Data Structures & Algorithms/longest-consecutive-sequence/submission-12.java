class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) seen.add(n);

        int count = 0, max = 0;
        for (int i = 0; i < nums.length; ++i) {
            int cur = nums[i];
            if (seen.contains(cur + 1)) continue;
            while (seen.contains(cur - 1)) {
                count++;
                cur--;
            }

            max = Math.max(max, count);
            count = 0;
        }

        return max + 1;
    }
}
