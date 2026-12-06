package leetcode;

public class ImageSmoother {
    public int[][] imageSmoother(int[][] img) {
        int rows = img.length;
        int cols = img[0].length;
        int[][] res = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            int rStart = Math.max(0, r - 1);
            int rEnd = Math.min(rows - 1, r + 1);

            for (int c = 0; c < cols; c++) {
                int cStart = Math.max(0, c - 1);
                int cEnd = Math.min(cols - 1, c + 1);

                int sum = 0;
                int count = 0;

                for (int nr = rStart; nr <= rEnd; nr++) {
                    for (int nc = cStart; nc <= cEnd; nc++) {
                        sum += img[nr][nc];
                        count++;
                    }
                }

                res[r][c] = sum / count;
            }
        }
        return res;
    }
}
