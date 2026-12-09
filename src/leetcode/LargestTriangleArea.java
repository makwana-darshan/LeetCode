package leetcode;

public class LargestTriangleArea {
    public double largestTriangleArea(int[][] points) {
        int n = points.length;
        double maxTwiceArea = 0;

        for (int i = 0; i < n; i++) {
            int ax = points[i][0];
            int ay = points[i][1];

            for (int j = i + 1; j < n; j++) {
                int bx = points[j][0] - ax;
                int by = points[j][1] - ay;

                for (int k = j + 1; k < n; k++) {
                    int cx = points[k][0] - ax;
                    int cy = points[k][1] - ay;

                    int twiceArea = Math.abs(bx * cy - cx * by);
                    if (twiceArea > maxTwiceArea) {
                        maxTwiceArea = twiceArea;
                    }
                }
            }
        }
        return maxTwiceArea * 0.5;
    }
}
