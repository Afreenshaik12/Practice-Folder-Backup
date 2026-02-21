public class AVL{
    static class Node{
        int data,height;
        Node left, right;

        Node(int data){
            this.data = data;
            height = 1;
        }
    }

    public static Node root;

    public static void preorder(Node root){
        if(root == null){
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);

    }

    public static int height(Node root){
        if(root == null){
            return 0;
        }
        return root.height;
    }

    static int max(int a, int b){
        return (a > b)?a : b;
    }

    public static int getBalance(Node root){
        if(root == null){
            return 0;
        }

        return height(root.left) - height(root.right);
    }

    public static Node leftRotate(Node x){
//here T2 plays the role of left substree of the root.left refer chatgpt
        Node y = x.right;
        Node T2 = y.left;

//perform rotation
        y.left = x;
        x.right = T2;

        //upadate heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        //return new root
        return y;
    }

    public static Node rightRotate(Node x){
        Node y = x.left;
        Node T2 = y.right;

        //rotate the nodes
        y.right = x;
        x.left = T2;

        //update the heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        //return the new node
        return y;
    }

    public static Node insert(Node root, int key){
        if(root == null){
            return new Node(key);
        }
        if(key > root.data){
            root.right = insert(root.right,key);
        }
        else if(key < root.data){
            root.left = insert(root.left,key);
        }
        else{
            return root;//no udplicates allowed
        }

        //update root height
        root.height = 1 + Math.max(height(root.left),height(root.right));

        //get the root's balance factor
        int bf = getBalance(root);

        //now that i have got my bf i will check for my cases
        //left left case
        if(bf > 1 && key < root.left.data){
            return rightRotate(root);
        }

        //right right case
        if(bf < -1 && key > root.right.data){
            return leftRotate(root);
        }

        //left right case
        if(bf > 1 && key > root.left.data){
            root.left = leftRotate(root.left);
            return rightRotate(root);

        }

        //right left case
        if(bf < -1 && key < root.right.data){
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;  //returned if AVL is balanced
    }

    public static void main(String[] args){
        root = insert(root,10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);

        preorder(root);
    }


}

