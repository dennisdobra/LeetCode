class Solution {
    public int halveArray(int[] nums) {
        PriorityQueue<Double> heap = new PriorityQueue<>(Comparator.reverseOrder());
        long total = 0;

        for (int num : nums) {
            total += num;
            heap.add((double)num);
        }

        int operations = 0;
        double target = total / 2.0;
        while (target > 0) {
            double largest = heap.remove();
            largest /= 2;

            target -= largest;

            heap.add(largest);
            operations++;
        }

        return operations;
    }
}