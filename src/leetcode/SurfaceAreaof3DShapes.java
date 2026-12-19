package leetcode;

public class SurfaceAreaof3DShapes {
    public int surfaceArea(int[][] grid) {
        int n = grid.length;
        int area = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int v = grid[i][j];
                if (v > 0) {
                    area += 4 * v + 2;
                }
                if (i + 1 < n) {
                    area -= 2 * Math.min(v, grid[i + 1][j]);
                }
                if (j + 1 < n) {
                    area -= 2 * Math.min(v, grid[i][j + 1]);
                }
            }
        }
        return area;
    }
}
