package leetcode;

public class SecondMinimumNodeInABinaryTree {
    public int findSecondMinimumValue(TreeNode root) {
        int minVal = root.val;
        long[] best = {Long.MAX_VALUE};
        dfs(root, minVal, best);
        return best[0] == Long.MAX_VALUE ? -1 : (int) best[0];
    }

    private void dfs(TreeNode node, int minVal, long[] best) {
        if (node == null || node.val >= best[0]) {
            return;
        }
        if (node.val > minVal) {
            best[0] = node.val;
            return;
        }
        dfs(node.left, minVal, best);
        dfs(node.right, minVal, best);
    }
}
