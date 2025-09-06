import java.util.List;
import java.util.ArrayList;



 class TreeNode {
      int data;
      TreeNode left;
      TreeNode right;
      TreeNode(int val) {
          data = val;
          left = null;
          right = null;
      }
  }

class Solution {
    public static  List<Integer> preorder(TreeNode root,List<Integer>ans) {
        List<Integer> list = new ArrayList<>();
        preOrder(root, list);
        return list;
    }

    public static  void preOrder(TreeNode root, List<Integer> list) {
        if (root == null) {
            return;
        }
        // corrected from root.val to root.data
        preOrder(root.left, list);
        list.add(root.data);
        preOrder(root.right, list);
    }

    public static void main(String[] args) {
        TreeNode root=new TreeNode(4)ret;
        root.left=new TreeNode(2);
        root.right=new TreeNode(5);
        root.left.left=new TreeNode(3);
        root.left.left.right=new TreeNode(9);
        root.left.left.right.left=new TreeNode(1);

        root.right.left=new TreeNode(7);
        root.right.right=new TreeNode(6);
        root.right.right.left=new TreeNode(8);

        List<Integer>list=new ArrayList<>();
//        4 2 3 9 1 5 7 6 8
        List<Integer>ans=preorder(root,list);
        System.out.println(ans);

    }
}
