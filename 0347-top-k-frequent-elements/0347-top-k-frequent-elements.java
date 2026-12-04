class Pair {
    int frequency;
    int value;

    public Pair(int frequency, int value) {
        this.frequency = frequency;
        this.value = value;
    }
}

class Solution {
    public int[] topKFrequent_(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Pair> heap = new PriorityQueue<>((a, b) -> a.frequency - b.frequency);

        for (var entry : map.entrySet()) {
            heap.add(new Pair(entry.getValue(), entry.getKey()));

            if (heap.size() > k) {
                heap.remove();
            }
        }

        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[i] = heap.remove().value;
        }

        return ans;
    }

    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));
        for (int num : map.keySet()) {
            heap.add(num);

            if (heap.size() > k) {
                heap.remove();
            }
        }

        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[i] = heap.remove();
        }

        return ans;
    }
}