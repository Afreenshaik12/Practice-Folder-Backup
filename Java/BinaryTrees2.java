import java.util.*;

public class BinaryTrees2{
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

    public static int height(Node root){
        if(root == null){
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);

        return Math.max(lh,rh)+1;
    }

    public static int count(Node root){
        if(root == null){
            return  0;
        }

        int leftCount = count(root.left);
        int rightCount = count(root.right);

        return leftCount + rightCount + 1;

    }

    public static int sumNodes(Node root){
        if(root == null){
            return 0;
        }

        int sumLeft = sumNodes(root.left);
        int sumRight = sumNodes(root.right);

        return sumLeft + sumRight + root.data;
    }

//this is the first approach to solve with high tc 
    public static int diam_1(Node root){// O(n^2)
        if(root  == null){
            return 0;
        }

        int ld = diam_1(root.left);
        int rd = diam_1(root.right);

        int lh = height(root.left);
        int rh = height(root.right);

        int selfdiam = lh + rh + 1;

        return Math.max(selfdiam , Math.max(lh,rh));
    }

    //this is the second approach where we create a class and solve of
    //them in the same function without calling new ones
    static class Info{
        int diam;
        int ht;

        public Info(int diam,int ht){
            this.diam = diam;
            this.ht = ht;
        }
    }

    public static Info diam2(Node root){
        if(root == null){
            return new Info(0,0);
        }

        Info leftInfo = diam2(root.left);
        Info rightInfo = diam2(root.right);

        int diam = Math.max(Math.max(leftInfo.diam , rightInfo.diam) , leftInfo.ht + rightInfo.ht + 1);
        int ht = Math.max(leftInfo.ht , rightInfo.ht) +1;

        return new Info(diam, ht);
    }

    public static boolean isIdentical(Node node,Node subRoot){
        //this will check respective chidren node are same or not
        if(node == null && subRoot == null){
            return true;
        }
        //all the conditions written from here are testing for not similar cases
        else if(node == null || subRoot == null || node.data != subRoot.data){
            return false;
        }

        if(!isIdentical(node.left,subRoot.left)){
            return false;
        }
        if(!isIdentical(node.right , subRoot.right)){
            return false;
        }
        return true;
    }

    public static boolean isSub(Node root,Node subRoot){
        //this is for the first step to the root node that matches the subRoot node value
        if(root == null){
            return false;
        }
        //find the root node match
        if(root.data == subRoot.data){
            return isIdentical(root,subRoot);
            
        }
        return isSub(root.left,subRoot) || isSub(root.right , subRoot);//even if any 1 is true isSub => True
    }

    public static void kthlevel(Node root,int k,int level){
        if(root == null){
            return ;
        }
        if(k == level){
            System.out.print(root.data + " ");
            return ;
        }

        kthlevel(root.left, k, level + 1);
        kthlevel(root.right,k,level+1);
    }

    public static boolean getPath(Node root,int n,ArrayList<Node> path){
        //base case 
        if(root == null){
            return false;
        //this says that the node v r searching for is not here 
        }
    //initially we store the roo then we check if it is there in the bt 
        path.add(root);

        if(root.data == n){
            return true;
        }

    //checking whether the node is present in either left or right subtree
        boolean foundLeft = getPath(root.left , n, path);
        boolean foundRight = getPath(root.right , n,path);

    //if it is present either in the right or left subtree then let node stay
        if(foundLeft || foundRight){
            return true;
        }

    //if the node is not present in either of them then simply remove the last element
        path.remove(path.size() -1);
        return false;

    }

    public static Node lca(Node root,int n1,int n2){
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root,n1,path1);
        getPath(root,n2,path2);

        //last common ancestor
        int i = 0;
        for(;i<path1.size() && i<path2.size(); i++){
            if(path1.get(i) != path2.get(i)){
                break;
            }
        }

        //last common node -> i-1;
        Node lca = path1.get(i-1);
        return lca;
    }

    public static int dis(Node root,int n){
        //root => lca 
        if(root == null){
            return -1;
        }
        if(root.data == n){
            return 0;
        }

        int leftdis = dis(root.left , n);
        int rightdis = dis(root.right , n);

        if(leftdis == -1 && rightdis == -1){
            return -1;
        }
        else if(leftdis == -1){
            return 1 + rightdis;
        }
        else{
            return 1 + leftdis;
        }
    }

    public static int minDistance(Node root,int n1,int n2){
        Node LCA = lca(root , n1, n2);
        int dist1= dis(LCA,n1);
        int dist2 = dis(LCA,n2);

        return dist1 + dist2;
    }

    public static void sumTree(Node root,Node newRoot){
        if()
    }

    public static void main(String args[]){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        Node subRoot = new Node(2);
        subRoot.left = new Node(4);
        subRoot.right = new Node(5);

        int n1 = 4;
        int n2 = 6;

        System.out.println(minDistance(root,n1,n2));

    }



}
