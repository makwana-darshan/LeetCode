package leetcode;

public class AvailableCapturesforRook {
    public int numRookCaptures(char[][] board) {
        int rookRow = -1;
        int rookCol = -1;

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (board[r][c] == 'R') {
                    rookRow = r;
                    rookCol = c;
                    break;
                }
            }
            if (rookRow != -1) {
                break;
            }
        }
        int captures = 0;
        captures += countCapture(board, rookRow, rookCol, -1, 0);
        captures += countCapture(board, rookRow, rookCol, 1, 0);
        captures += countCapture(board, rookRow, rookCol, 0, -1);
        captures += countCapture(board, rookRow, rookCol, 0, 1);
        return captures;
    }

    private int countCapture(char[][] board, int r, int c, int dr, int dc) {
        r += dr;
        c += dc;
        while (r >= 0 && r < 8 && c >= 0 && c < 8) {
            char cell = board[r][c];
            if (cell == 'B') {
                return 0;
            }
            if (cell == 'p') {
                return 1;
            }
            r += dr;
            c += dc;
        }
        return 0;
    }
}
