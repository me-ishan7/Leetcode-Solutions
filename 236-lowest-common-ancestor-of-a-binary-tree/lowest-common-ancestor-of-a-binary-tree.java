class Solution {

    TreeNode ans = null;

    public TreeNode lowestCommonAncestor(
        TreeNode root, TreeNode p, TreeNode q) {

        solve(root, p, q);

        return ans;
    }

    public int solve(TreeNode root, TreeNode p, TreeNode q) {

        if(root == null) return 0;

        int left = solve(root.left, p, q);
        int right = solve(root.right, p, q);

        int self = (root == p || root == q) ? 1 : 0;

        int total = self + left + right;

        if(total == 2 && ans == null) {
            ans = root;
        }

        return total;
    }
}