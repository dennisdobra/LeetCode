class Solution {
    public int lastStoneWeight(int[] stones) {
        // create a max heap
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());

        // add all stones to the heap (N * LogN)
        for (int stone : stones) {
            heap.add(stone);
        }

        while (heap.size() >= 2) {
            int first = heap.remove();
            int second = heap.remove();

            if (first == second) continue;

            heap.add(first - second);
        }

        return heap.size() == 0 ? 0 : heap.peek();
    }
}