import java.util.ArrayList;
import java.util.List;

public class TreeNode {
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
    public  static List<Integer> rightSideView(TreeNode root) {
        List<Integer>res=new ArrayList<>();
        RightSideRec(root,res,0);
        return res;



    }
    public static void RightSideRec(TreeNode node, List<Integer> res,int level){

        if(node==null){
            return;
        }
        if(level==res.size()){
            res.add(node.data);
        }
        RightSideRec(node.right,res,level+1);
        RightSideRec(node.left,res,level+1);
    }

    public static void main(String[] args) {
        TreeNode root=new TreeNode(1);
        root.right=new TreeNode(2);
        root.right.right=new TreeNode(3);
        root.left=new TreeNode(5);
        root.left.left=new TreeNode(6);
        root.left.left.left=new TreeNode(7);
        List<Integer>ans= rightSideView(root);
        System.out.println(ans);


    }
}