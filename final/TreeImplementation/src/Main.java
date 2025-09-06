import java.util.List;

class Tree{
    int value;
    Tree left;
    Tree right;
    public Tree(int value){
        this.value=value;
    }
}

public class Main {
    public static void display(Tree root){
        if(root==null){
            return;
        }

        display(root.left);

        display(root.right);
        System.out.println(root.value);
    }
    public static void main(String[] args) {
        Tree root=new Tree(20);
        root.left=new Tree(30);
        root.left.left=new Tree(40);
        root.left.right=new Tree(50);
        root.right=new Tree(10);
        root.right.left=new Tree(60);
        root.right.right=new Tree(70);
        display(root);


    }
}