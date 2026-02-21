import java.util.*;

public class Backtracking{
    public static void changeArr(int arr[],int i,int val){
        //first fill the values in the array the backtrack and reduce it with 2
        //base case
        if(i==arr.length){
            printArr(arr);
            return;
        }


        //recursion case
        //first assign the value at the i
        arr[i]=val;
        changeArr(arr,i+1,val+1);//fnx call step
        arr[i]=arr[i]-2;//backtracking step
//since we have run this n main func and n for backtracking so total 2n
//hence time complexity is O(n) == scc
// int arr[]=new int[5];
//         changeArr(arr,0,1);
//         printArr(arr);

    }

    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void find_subsets(String str,String ans,int i){
        //finding all possible base cases 
        //str is the main string 
        //ans will store the subsets temp
        //i tells which char it is checking 

        //base case
        if(i==str.length()){
            if(ans.length()==0){
                System.out.println("Null subset");
                return ;
            }
            System.out.println(ans);
            return ;
        }


        //recusrion work
        //yes choice
        find_subsets(str,ans+str.charAt(i),i+1);
        //no choice
        find_subsets(str,ans,i+1);

        // String str="abc";
        // String ans="";
        // find_subsets(str,ans,0);
    }

    public static void find_permutations(String str,String ans){
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        //recusrsion
        for(int i=0;i<str.length();i++){
            char curr=str.charAt(i);
            String Newstr=str.substring(0,i) + str.substring(i+1);
            find_permutations(Newstr,ans+curr);
        }
        // TC:O(n*n!)
        // String str="abc";
        // String ans="";
        // find_permutations(str,ans);

    }

    public static boolean isSafe(char board[][],int row,int col){
        //vertical up check
        for(int i=row-1;i>=0;i--){
            if(board[i][col]=='Q'){
                return false;
            }
        }
        //diag left up check
        for(int i=row-1,j=col-1;i>=0 && j>=0; i--,j--){
            if(board[i][j]=='Q'){
                return false
            }
        }
        //diag right up check
        for(int i=row-1;i>=0;i++){
            if(board[row][col++]=='Q'){
                return false;
        }
        return true;
    }

    public static void nQueens(char board[][],int row){
        //base case
        if(row == board.length){
            print_2D(board);
            return ;
        }
        //col loop
        for(int j=0;j<board.length;j++){
            if(isSafe(board,row,j)){
                board[row][j]='Q';
                nQueens(board,row+1); 
                board[row][j]='X';
            }

        }
    }

    public static void print_2D(char board[][]){
        System.out.print("---------chess Borad------------\n");
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        int n=2;
        char board[][]=new char[n][n];
        //initialize
        for(int i=0; i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='X';
            }
        }
        nQueens(board,0);
        
    }
}