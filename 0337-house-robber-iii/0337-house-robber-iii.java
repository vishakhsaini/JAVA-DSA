class Solution {
    public int rob(TreeNode root) {
        Map<TreeNode, Integer> map = new HashMap<>();
        return robChildren(root, map);
    }

    public int robChildren(TreeNode root, Map<TreeNode, Integer> map){
        if(root == null) return 0;
        Integer val = map.get(root);
        if(val != null) return val;
        
        int curr = root.val 
            + (root.right == null ? 0 : robChildren(root.right.left, map)) 
            + (root.right == null ? 0 : robChildren(root.right.right, map)) 
            + (root.left == null ? 0 : robChildren(root.left.left, map)) 
            + (root.left == null ? 0 : robChildren(root.left.right, map));
            
        int notCurr = robChildren(root.right, map) + robChildren(root.left, map);
        curr = Math.max(curr, notCurr);
        map.put(root, curr);
        return curr;
    }
}