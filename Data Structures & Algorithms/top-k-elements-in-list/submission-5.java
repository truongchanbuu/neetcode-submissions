class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freqs = new HashMap<>();
        for (int n : nums) {
            freqs.put(n, freqs.getOrDefault(n, 0) + 1);
        }

        int n = nums.length;
        PriorityQueue<Integer> topK = new PriorityQueue<>(Comparator.comparingInt(freqs::get));
        for (int key : freqs.keySet()) {
            topK.offer(key);
            if (topK.size() > k) {
                topK.poll();
            }
        }

        int[] res = new int[k];
        int i = 0;
        for (int key : topK) {
            res[i++] = key;
        }

        return res;
    }
}
