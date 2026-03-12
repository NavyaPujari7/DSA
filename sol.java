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
class sol {
    public boolean isSymmetric(TreeNode root) {
        if(root.left==null && root.right==null){
            return true;
        }
        if(root.left==null || root.right==null){
            return false;
        }
        return  same(root.left,root.right);
    }
    boolean same(TreeNode Nleft, TreeNode Nright ){
        if(Nleft==null && Nright==null){
            return true;
        }
        if(Nleft==null || Nright==null ||Nleft.val != Nright.val ){
            return false;
        }
            System.out.println(Nleft.val+" "+Nright.val);
        return same(Nleft.right, Nright.left) && same(Nleft.left, Nright.right);
    }

}