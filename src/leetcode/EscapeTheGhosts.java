package leetcode;

public class EscapeTheGhosts {
    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        int tx = target[0];
        int ty = target[1];
        int myDist = Math.abs(tx) + Math.abs(ty);
        for (int[] ghost : ghosts) {
            int ghostDist = Math.abs(ghost[0] - tx) + Math.abs(ghost[1] - ty);
            if (ghostDist <= myDist) {
                return false;
            }
        }
        return true;
    }
}
