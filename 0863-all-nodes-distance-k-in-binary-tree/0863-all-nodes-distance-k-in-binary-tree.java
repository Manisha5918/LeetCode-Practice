/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
import java.util.*;

class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> p = new HashMap<>();
        dfs(root, null, p);

        Queue<TreeNode> q = new LinkedList<>(List.of(target));
        Set<TreeNode> vis = new HashSet<>(List.of(target));

        while (!q.isEmpty() && k-- > 0) {
            for (int i = q.size(); i > 0; i--) {
                TreeNode n = q.poll();
                for (TreeNode next : new TreeNode[]{n.left, n.right, p.get(n)}) {
                    if (next != null && vis.add(next)) q.offer(next);
                }
            }
        }

        List<Integer> res = new ArrayList<>();
        for (TreeNode n : q) res.add(n.val);
        return res;
    }

    void dfs(TreeNode n, TreeNode par, Map<TreeNode, TreeNode> p) {
        if (n == null) return;
        p.put(n, par);
        dfs(n.left, n, p);
        dfs(n.right, n, p);
    }
}