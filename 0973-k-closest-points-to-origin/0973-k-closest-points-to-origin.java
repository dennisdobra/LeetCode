class Point {
    int x;
    int y;
    double distance;

    public Point(int x, int y, double distance) {
        this.x = x;
        this.y = y;
        this.distance = distance;
    }
}

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Point> heap = new PriorityQueue<>((a, b) -> Double.compare(b.distance, a.distance));

        for (int[] point : points) {
            int x = point[0];
            int y = point[1];

            heap.add(new Point(x, y, getDistance(x, y)));

            if (heap.size() > k) {
                heap.remove();
            }
        }

        int[][] ans = new int[k][2];
        for (int i = 0; i < k; i++) {
            Point point = heap.remove();

            ans[i][0] = point.x;
            ans[i][1] = point.y;
        }

        return ans;
    }

    double getDistance(int x, int y) {
        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }
}