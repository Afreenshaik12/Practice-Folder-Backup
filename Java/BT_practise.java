import java.util.*;

public class BT_practise{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }


    public static Node removeX(Node root,int x){
        if(root == null){
            return null;
        }

        //fix the children
        root.left = removeX(root.left,x);
        root.right = removeX(root.right,x);

        //delete the node
        if(root.data == x){
            return null;
        }
        return root;

        // root=removeX(root,5);
        // inorder(root);=>this is the input
    }

    public static void inorder(Node root){
        if(root == null){
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static boolean isUnivalued(Node root){
        if(root == null){
            return true;
        }

        if(root.left != null && root.data == root.left.data){
            return false;
        }

        if(root.right != null && root.data == root.right.data){
            return false;
        }

        return isUnivalued(root.left) && isUnivalued(root.right);


    }

    public static void main(String args[]){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        Node root1 = new Node(2);
        root1.left = new Node(6);
        root1.right = new Node(3);
        root1.left.left = new Node(5);
        root1.left.right = new Node(8);

        boolean univalued = isUnivalued(root1);
        if(univalued){
            System.out.println("It is univalued");
        }
        else{
            System.out.println("It is not univalued");
        }
    }
}