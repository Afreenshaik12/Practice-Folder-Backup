// // Bubble sort code:we push the bigger number to last
// import java.util.*;
// public class Sorting{
//     public static void main(String args[]){
//         int arr[]={5,4,1,3,2};
//         for(int i=0;i<arr.length-1;i++){
//             for(int j=0;j<arr.length-1-i;j++){
//                 if(arr[j]>arr[j+1]){
//                     int temp=arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                 }
//             }
//         }
//         System.out.print("The sorted array is:");
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

// // Selection sort:
// import java.util.*;

// public class Sorting{
//     public static void main(String args[]){
//         int arr[]={5,4,1,3,2};
//         for(int i=0;i<arr.length-1;i++){
//             int min=i;
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[min]>arr[j]){//if we change the sign to < we will get the reverse form
//                     min=j;
//                 }
//             }
//             int temp=arr[min];
//             arr[min]=arr[i];
//             arr[i]=temp;
//         }
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]);
//         }
//     }
// }

// // Insertion sort:
// import java.util.*;

// public class Sorting{
//     public static void main(String args[]){
//         int arr[]={5,4,1,3,2};
//         for(int i=0;i<arr.length;i++){
//             int curr=arr[i];
//             int prev=i-1;
//             //finding out the correct position to insert
//             while(prev>=0 && arr[prev]>curr){
//                 arr[prev+1]=arr[prev];
//                 prev--;
//             }
//             //insertion
//             arr[prev+1]=curr;
//         }
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]);
//         }
//     }
// }

// Inbuilt sort by importing Arrays ad Collections 
// import java.util.Arrays;
// import java.util.Collections;

// public class Sorting{
//     public static void main(String args[]){
//         Integer arr[]={5,4,1,3,2};
//         Arrays.sort(arr,Collections.reverseOrder());
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]);
//         }
//     }
// }


// //Counting sort
// import java.util.*;

// public class Sorting{
//     public static void main(String args[]){
//         int arr[]={1,4,1,3,2,4,3,7};
//         int max=Integer.MIN_VALUE;
//         for(int i=0;i<arr.length;i++){
//             max=Math.max(max,arr[i]);
//         }
//         int count[]=new int[max+1];
//         for(int i=0;i<arr.length;i++){
//             count[arr[i]]++;
//         }
//         int j=0;
//         for(int i=0;i<count.length;i++){
//             while(count[i]>0){
//                 arr[j]=i;
//                 j++;
//                 count[i]--;
//             }
//         }
//         for(int i=0;i<count.length;i++){
//             System.out.print(count[i]);
//         }
//     }
// }

import java.util.*;

public class Sorting{

    public static void print_arr(int arr[]){
        for(int i=0;i<=arr.length-1;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void merge(int arr[],int si ,int mid ,int ei){
        int temp[]=new int[ei-si+1];
        int i=si;
        int j=mid+1;
        int k=0;

        while(si<=mid && ei>=mid){
            if(arr[i]>arr[j]){
                temp[k++]=arr[i++];
            }
            else{
                temp[k++]=arr[j++];
            }
        }

        while(i <= mid){//if any value are remaining in the left half 
            temp[k++]=arr[i++];
        }

        while(j <= ei){
            temp[k++]=arr[j++];
        }

        for(int x=0;x<=ei;x++){
            arr[x]=temp[x];
        }

    }

    public static void merge_sort(int arr[],int si,int ei){//if any values are remaining in the right half
        //base case
        if(si>=ei){
            return;
        }
        else{
            int mid=si+(ei-si)/2;
            merge_sort(arr,si,mid);//left part
            merge_sort(arr,mid+1,ei);//right part

            merge(arr,si,mid,ei);//merging the two sorted half stored in the temp

        }
    }

    public static void quick_sort(int arr[],int si,int ei){
        //pivot=last elements
        int p_index=partition(arr,si,ei);//gives the index of the pivot
        quick_sort(arr, si, p_index);//left part
        quick_sort(arr, p_index+1, ei);//right part

    }

    public static int partition(int arr[],int si,int ei){
        int pivot=arr[ei];
        int i=si-1;//to make place for elements smaller than pivot
        
        for(int j=si; j<ei ;j++){
            if(arr[j]<=pivot){
                i++;
                //swap
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        i++;
        int temp=pivot;
        arr[ei]=arr[i];//since in functions we have 
                        // call by value in that case
                        //  values assigned to varibale
                        //  will not be applied to the actual place
        arr[i]=temp;
        return i;
    }

    public static void optimized_bubble_sort(int arr[]){
        for(int i=0; i<arr.length; i++){
            boolean swapped=false;
            for(int j=0; j<arr.length-i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp= arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= temp; 
                    swapped=true;                               
                }
            }
            if(swapped==false){
                break;
            }
        }
    }

    public static void main(String args[]){
        int arr[]={6,3,9,8,2};
        optimized_bubble_sort(arr);
        print_arr(arr);
    }
}