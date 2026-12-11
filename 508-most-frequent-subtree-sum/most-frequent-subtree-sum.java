/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

import java.util.*;

class Solution {
    Map<Integer, Integer> map = new HashMap<>();
    int maxCount = 0;

    public int[] findFrequentTreeSum(TreeNode root) {
        if (root == null) {
            return new int[0];
        }

        calculateSum(root);

        List<Integer> result = new ArrayList<>();

        for (int sum : map.keySet()) {
            if (map.get(sum) == maxCount) {
                result.add(sum);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    private int calculateSum(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftSum = calculateSum(node.left);
        int rightSum = calculateSum(node.right);

        int sum = node.val + leftSum + rightSum;

        int count = map.getOrDefault(sum, 0) + 1;
        map.put(sum, count);

        maxCount = Math.max(maxCount, count);

        return sum;
    }
}
