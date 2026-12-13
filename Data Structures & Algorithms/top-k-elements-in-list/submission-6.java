class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freqs = new HashMap<>();
        for (int n : nums) {
            freqs.put(n, freqs.getOrDefault(n, 0) + 1);
        }

        PriorityQueue<Integer> top = new PriorityQueue<>(Comparator.comparingInt(freqs::get));
        for (int key : freqs.keySet()) {
            top.offer(key);
            if (top.size() > k) top.poll();
        }

        int[] res = new int[k];
        int i = 0;
        for (int t : top) {
            res[i++] = t;
        }
        return res;
    }
}
