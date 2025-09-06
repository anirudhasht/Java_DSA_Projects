
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Node{
    int value;
    Node left;
    Node right;
    public Node(int value){
        this.value=value;
    }


}
public class Main {
    public static List<Integer> bfs(Node root) {
        Queue<Node> queue = new LinkedList<>();
        List<Integer> ans=new ArrayList<>();
        if (root == null) {
            return ans;
        }

        queue.add(root);
        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            System.out.print(curr.value + " ");
            ans.add(curr.value);
            if (curr.left != null) {
                queue.offer(curr.left);
            }
            if (curr.right != null) {
                queue.offer(curr.right);
            }


        }
        return ans;
    }

    public static void main(String[] args){
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        root.left.left.left=new Node(8);
        root.left.left.right=new Node(9);
//        Node ans=insertTree(7,root);
//         display(ans);
        List<Integer>ans= bfs(root);
//        System.out.println(ans);


    }
}