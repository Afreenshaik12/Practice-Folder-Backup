//String compressor function
// import java.util.*;

// public class SB{
//     public static String comp(String str){
//         StringBuilder sb=new StringBuilder("");
        
//         for(int i=0;i<str.length();i++){
//             Integer count=1;
//             while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
//                     count+=1;
//                     i++;
//             }
//             sb.append(str.charAt(i));
//             if(count>1){
//                 sb.append(count.toString());
//             }
//         }
//         return sb.toString();
//     }
//     public static void main(String args[]){
//         String str="aaabbbccc";
//         System.out.println(comp(str));
//     }
// }

//Practice question 
//How may lowercase vowels occured in string;
import java.util.*;

public class SB{
    public static int count_vowels(String str){
        int count=0;
        String vowels="aeiou";
        for(int i=0;i<str.length();i++){
            for(int j=0;j<vowels.length();j++){
                if(str.charAt(i)==vowels.charAt(j)){
                    count+=1;
                }
            }
        }
        return count;
    }
    public static void main(String args[]){
        String str="Razia";
        System.out.println(count_vowels(str));
    }
}