package leetcode;

public class DeleteColumnstoMakeSorted {
    public int minDeletionSize(String[] strs) {
        int row = strs.length;
        int col = strs[0].length();
        int deleted = 0;
        for (int i = 0; i < col; i++) {
            for (int j = 1; j < row; j++) {
                if (strs[j - 1].charAt(i) > strs[j].charAt(i)) {
                    deleted++;
                    break;
                }
            }
        }
        return deleted;
    }
}
