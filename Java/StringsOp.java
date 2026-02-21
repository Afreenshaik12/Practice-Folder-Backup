//to check the palindrome
// import java.util.*;

// public class StringsOp{
//     public static boolean palindrome(String str){
//     int n=str.length();
//     for(int i=0;i<n/2;i++){
//         if(str.charAt(i)!=str.charAt(n-i-1)){
//             System.out.println(str+" is not a palindrome.");
//             return false;
//         }
//     }
//     System.out.println(str+" It is a palindrome.");
//     return true;
// }


//     public static void main(String args[]){
//     String str="afreen";
//     palindrome(str);
//     }
// }

//To find the shortest distance
// import java.util.*;
// public class StringsOp{
//     public static int Shortest_path(String path){
//         int x=0;
//         int y=0;
//         int n=path.length();
//         for(int i=0;i<n;i++){
//             if(path.charAt(i)=='N'){
//                 y++;
//             }
//             if(path.charAt(i)=='S'){
//                 y--;
//             }
//             if(path.charAt(i)=='W'){
//                 x--;
//             }
//             else if(path.charAt(i)=='E'){
//                 x++;
//             }
//         }
//         double distance=Math.sqrt(Math.pow(x,2)+Math.pow(y,2));
//         System.out.println("The shortest distance is:"+distance);
//         return 0;
//     }
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         String path;
//         path=sc.next();
//         Shortest_path(path);

//     }
// }


//PRINT THE LARGEST STRING;
import java.util.*;

public class StringsOp{
    public static Boolean largest(String str1,String str2,String str3){
        String largest_string=(str1.length()>str2.length() && str1.length()>str3.length())?str1:((str2.length()>str3.length())?str2:str3);
        System.out.println(largest_string+" is the largest string out of the given");
        return true;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str1=sc.next();
        String str2=sc.next();
        String str3=sc.next();
        largest(str1,str2,str3);
    }
}