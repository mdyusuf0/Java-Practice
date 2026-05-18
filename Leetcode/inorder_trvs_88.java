import java.util.*;

    

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
    helper(root, list);
         return list;
        
    }
    public List<Integer> helper(TreeNode root,List<Integer> list){
         
        if(root==null){
            return list;
        }
         helper(root.left,list);
        list.add(root.val);
        helper(root.right,list);

        return list;
    }
} 
class inorder_trvs_88 {
    

public class Main {
    public static void main(String[] args) {

        // Example input: [1,null,2,3]
        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(2);
        root.right.left = new TreeNode(3);

        Solution sol = new Solution();
        List<Integer> result = sol.inorderTraversal(root);

        System.out.println(result);
    }
    }
}
