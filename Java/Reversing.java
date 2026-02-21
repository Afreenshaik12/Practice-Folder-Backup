// print all the pairs possible in an array 
// import java.util.*;

// public class Reversing{
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10};
//         int n=numbers.length;
//         for(int i=0;i<n;i++){
//             for(int j=i+1;j<n;j++){
//                 System.out.print("("+numbers[i]+","+numbers[j]+")\t");
//             }
//             System.out.println();
//         }
//     }
// }

//printing all the subarrays possible
// import java.util.*;

// public class Reversing{
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10};
//         int n=numbers.length;
//         for(int i=0;i<n;i++){
//             int start=i;
//             for(int j=1;j<n;j++){
//                 int end=j;
//                 for(int k=start;k<=end;k++){
//                     System.out.print(numbers[k]+" ");
//                 }
//                 System.out.println();
//             }
//             System.out.println();
//         }
//     }
// }

//max Subarray Sum
//Bruce Force method
// import java.util.*;
// public class Reversing{
//     public static void main(String args[]){
//         int numbers[]={1,-2,6,-1,3};
//         int n=numbers.length;
//         int max=Integer.MIN_VALUE;
//         int sum=0;
//         for(int i=0;i<n;i++){
//             int start=i;
//             for(int j=1;j<n;j++){
//                 int end=j;
//                 sum=0;
//                 for(int k=start;k<=end;k++){
//                     sum+=numbers[k];
//                 }
//                 System.out.println(sum);
//                 if(sum>max){
//                     max=sum;
//                 }
//             }
            
//         }
//         System.out.println("max:"+max);
//     }
// }

//Prefix method
import java.util.*;
public class Reversing{
    public static void main(String args[]){
        int numbers[]={1,-2,6,-1,3};
        int n=numbers.length;
        int max=Integer.MIN_VALUE;
        int sum=0;
        int prefix[]=new int[numbers.length];

        for(int i=1;i<=prefix.length;i++){
            prefix[i]=prefix[i-1]+numbers[i];
        }
        for(int i=0;i<n;i++){
            int start=i;
            for(int j=1;j<n;j++){
                int end=j;
                
                sum=start==0?prefix[end]:prefix[end]-prefix[start-1];
                
                if(sum>max){
                    max=sum;
                }
            }
            
        }
        System.out.println("max:"+max);
    }
}