//General form of creating a matrix
// import java.util.*;

// public class Arrays2D{

//     public static void main(String args[]){
//         int matrix[][]=new int[3][3];
//         int n=3;
//         int m=3;
//         Scanner sc=new Scanner(System.in);
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 matrix[i][j]=sc.nextInt();
//             }
//         }

//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 System.out.print(matrix[i][j]+" ");
//             }
//             System.out.println();
//         }
//         Search(matrix,6);
//    }
//    public static boolean Search(int matrix[][],int key){
//         for(int i=0;i<matrix.length;i++){
//             for(int j=0;j<matrix[0].length;j++){
//                 if(matrix[i][j]==key){
//                     System.out.println("Key found at :("+i+","+j+")");
//                     return true;
//                 }
//             }
//         }
//         System.out.println("key not found");
//             return false;        
//     }
// }

//Diogonal sum (n=m)
// import java.util.*;

// public class Arrays2D{
// public static int diagonal_matrix(int matrix[][]){//this function is not really optimized because the time complexity is O(n^2)
//     int sum=0;
//     for(int i=0;i<matrix.length;i++){
//         for(int j=0;j<matrix[0].length;j++){
//             if(i==j){
//                 sum+=matrix[i][j];
//             }
//             else if(i+j==matrix.length-1){
//                 sum+=matrix[i][j];
//             }
//         }
//     }
//     System.out.println(sum);
//     return 0;
// }

// public static int diagonal_sum(int matrix[][]){
//     //this is a optimzed function with linera complexity
//     int sum=0;
//     for(int i=0;i<matrix.length;i++){
//         sum+=matrix[i][i];//pd
//         if(i!=matrix.length-i-1){
//             sum+=matrix[i][matrix.length-i-1];
//         }
//     }
//     System.out.println(sum);
//     return 0;
 
// }
//     public static void main(String args[]){
//         int matrix[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};

//         diagonal_matrix(matrix);// worst quadratic time complexity
//         diagonal_matrix(matrix);//best linear time complexity

//     }
// }

//Serach a key in the sorted array in col wise and row wise
import java.util.*;

public class Array2D{
    public static void main(String args[]){
        
    }
}