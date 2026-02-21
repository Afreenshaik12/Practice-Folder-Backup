import java.util.*;

public class BST{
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

    public static Node insert(Node root, int val){
        if(root == null){
            root = new Node(val);
            return root;
        }

        if(root.data > val){
            //left subtree
            root.left = insert(root.left,val);
        }
        else {
            //right substree
            root.right = insert(root.right , val);
        }

        return root;

        // for(int i=0;i<values.length;i++){
        //     root = insert(root, values[i]);
        // }
    }

    public static void inorder(Node root){
        if(root == null){
            return ;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static boolean search(Node root,int key){
        if(root == null){
            return false;
        }

        if(root.data == key){
            return true;
        }

        if(root.data > key){
            return search(root.left,key);
        }
        else if(root.data < key){
            return search(root.right,key);
        }
        return false;

    //     if(search(root,545435454)){
    //     System.out.println("Key is present in the tree");
    //    }
    //    else{
    //     System.out.println("Key is not present in the tree");
    //    }
        
    }

    public static Node deleteNode(Node root,int val){
        if(root == null){
            return null;
        }
        if(root.data < val){
            root.right = deleteNode(root.right,val);//while deleting a node it should point to the next node of the node that 
            //has to be deleted for that we need to assing it 
        }
        else if(root.data > val){
            // similarly we are the left node afetr deleting it
            root.left = deleteNode(root.left , val);
        }
        else{
            //case-1 => no child node/ leaf node
            if(root.right == null && root.left == null){
                return null;
            }

            //case-2 => one single child
            if(root.left == null){
                return root.right;
            }
            else if(root.right == null){
                return root.left;
            }

            //case-3 => two children 
            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;
            root.right = deleteNode(root.right , IS.data);
        }
        return root;

        // inorder(root);
        // System.out.println();

        // root = deleteNode(root , 5);
        // System.out.println();

        // inorder(root);
    }

    public static Node findInorderSuccessor(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }

    public static void printfRange(Node root,int k1,int k2){
        if(root == null){
            return ;
        }

        //case-1 => k1=<root<=k2
        if(root.data >= k1 && root.data <= k2){
            printfRange(root.left,k1,k2);
            System.out.print(root.data + " ");
            printfRange(root.right,k1,k2);
        }

        //case-2 => root > k2
        else if(root.data > k2){
            printfRange(root.left ,k1,k2);
        }

        //case-3 => root < k1
        else{
            printfRange(root.right,k1,k2);
        }

        // printfRange(root,5,12);
    }

    

    public static boolean isValidBST(Node root){
        return validate(root,Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public static boolean validate(Node root,long min,long max){
        if(root == null){
            return true;
        }

        if(root.data <= min || root.data >= max){
            return false;
        }

        return validate(root.left,min,root.data) && validate(root.right,root.data,max);

        // if(isValidBST(root) == true){
        //     System.out.print("yes! it is a valid BST");
        // }
        // else{
        //     System.out.print("No! it is not a valid BST");
        // }
    }

    public static Node mirror(Node root){
        if(root == null){
            return null;
        }

        Node left = mirror(root.left);
        Node right = mirror(root.right);
 
        root.left = right;
        root.right = left;

        return root;
    }

    public static void preorder(Node root){
        if(root == null){
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static Node arrayToBST(int arr[],int si,int ei){
        if(si > ei){
            return null;
        }
        int mid = (si + ei)/2;

        Node root = new Node(arr[mid]);

        root.left = arrayToBST(arr,si,mid-1);
        root.right = arrayToBST(arr,mid+1,ei);

        return root;  
        
    }

    public static void getInorder(Node root,ArrayList<Integer> inorder){
        if(root == null){
            return;
        }

        getInorder(root.left,inorder);
        inorder.add(root.data);
        getInorder(root.right,inorder);
    }

    public static Node createBST(ArrayList<Integer> inorder,int si,int ei){
        if(si > ei){
            return null;
        }
        int mid = (si + ei)/2;

        Node root = new Node(inorder.get(mid));

        root.left = createBST(inorder,si,mid-1);
        root.right = createBST(inorder , mid+1, ei);

        return root;
        // Node root = new Node(8);
        // root.left = new Node(6);
        // root.left.left = new Node(5);
        // root.left.left.left = new Node(3);

        // root.right = new Node(10);
        // root.right.right = new Node(11);
        // root.right.right.right = new Node(12);

        // root = balancedBST(root);
        // preorder(root);  
    }

    public static Node balancedBST(Node root){
    //inorder sequence 
        ArrayList<Integer> inorder = new ArrayList<>();
        getInorder(root, inorder);

    //sorted array => balanced BST
        root = createBST(inorder, 0, inorder.size()-1);

        return root;
    }

    public static int sumInRange(Node root,int l,int r){
        if(root == null){
            return 0;
        }

        if(root.data < l || root.data > r){
            return 0;
        }
        
        return root.data + sumInRange(root.left,l,r) + sumInRange(root.right,l,r);

        // int sum = sumInRange(root,10,70);
        // System.out.print(sum);
    }

    public static void BSTtoArray(Node root,ArrayList<Integer> values){
        if(root == null){
            return ;
        }

        BSTtoArray(root.left,values);
        values.add(root.data);
        BSTtoArray(root.right,values);
    }

    public static int findAbsDiff(Node root,int k){
        ArrayList<Integer> values = new ArrayList<>();
        BSTtoArray(root,values);

        ArrayList<Integer> diff = new ArrayList<>();

        for(int i=0;i<values.size();i++){
            diff.add(Math.abs(values.get(i)-k));
        }

        int min = 0;
        for(int i=0;i<diff.size();i++){
            if(diff.get(min) > diff.get(i)){
                min = i;
            }
        }

        return values.get(min);
    }


    public static void main(String args[]){
        Node root = new Node(8);
        root.left = new Node(5);
        root.left.left = new Node(3);
        root.left.right = new Node(6);

        root.right = new Node(11);
        root.right.right = new Node(20);

        System.out.print(kthSmallest(root,3));


    }
}