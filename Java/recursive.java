import java.util.*;

public class recursive{
    public static void Decrease(int n){
        if(n==1){
            System.out.print(n+" ");
            return;
        }else{
            System.out.print(n+" ");
            Decrease(n-1);
        }
    }

    public static void Increase(int n){
        if(n==1){
            System.out.print(n+" ");
            return;
        }else{
            Increase(n-1);
            System.out.print(n+" ");
        }
    }

    public static int factorial(int n){
        if(n==1){
            return n;
        }
        else{
            return n*factorial(n-1);
        }
    }

    public static int sum(int n){
        if(n==1){
            return 1;
        }
        else{
            return n + sum(n-1);
        }
    }

    public static int fibonacci(int n){
        if(n==1){
            return 1;
        }else if(n==0){
            return 0;
        }
        else{
            return fibonacci(n-1)+fibonacci(n-2);
        }
    }

    public static boolean array_sort(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return array_sort(arr,i+1);


    }

    public static int power_x_n(int x,int n){//time complexity is O(n)
        if(n==0){
            return 1;
        }
        else{
            return x * power_x_n(x,n-1);
        }
    }

    public static int power_optimized(int x,int n){//O(logn);
        if(n==0){
            return 1;
        }

        int halfpower=power_optimized(x,n/2);
        int result=halfpower * halfpower;

        if(n%2 != 0){//if n is odd case
            result=result*x;
        }
        return result;

    }

    public static int tiling(int n){//2 x n(floor size)
        if(n==0 || n==1){
            return 1;
        }
        //vertical choice
        int fnm1=tiling(n-1);

        //horizontal choice
        int fnm2=tiling(n-2);

        int total_ways=fnm1+fnm2;
        return total_ways;
    }

    public static void unique(String str,int index, StringBuilder new_str,boolean map[]){
        //base case
        if(index==str.length()){
            System.out.println(new_str);
            return;
        }
        //main kaam
        char curr_char=str.charAt(index);
        if(map[curr_char-'a']==true){
            //duplicate char so ignoring it n moving to the other.
            unique(str,index+1,new_str,map);
        }
        else{
            //if not duplicate then store it as true and then change then add it in new_str
            map[curr_char-'a']=true;
            new_str.append(curr_char);
            unique(str,index+1,new_str,map);
        }
        return;
    }

    public static int frnds_pairing(int n){
        if(n==1 || n==2){
            return n;
        }

        return frnds_pairing(n-1)+ (n-1)*frnds_pairing(n-2);
    }

    public static String binary_strings(int n,int last_place,String str){//when no consecutive ones 
        if(n==0){
            System.out.println(str);
            return str;
        }
        binary_strings(n-1,0,str+"0");
        if(last_place==0){
            binary_strings(n-1,1,str+"1");
        }
        return str;
    }

    public static String binary_strings_no_0(int n,int last_place,String str){
        if(n==0){
            System.out.println(str);
            return str;
        }
        binary_strings_no_0(n-1,1,str+"1");
        if(last_place==1){
            binary_strings_no_0(n-1,0,str+"0");
        }
        return str;
    }

    


    public static void main(String args[]){
        binary_strings_no_0(3,1,"");
        
    }

    
}