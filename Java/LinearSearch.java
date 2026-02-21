//basic format for linear search.
import java.util.*;
public class Arrays{
    public static int LinearSerach(int numbers[],int key){
        for(int i=1;i<numbers.length;i++){
            if(numbers[i]==key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int numbers[]={2,4,6,8,10,12,14,16};
        int key=10;
        int result=LinearSerach(numbers,key);
        if(result!=-1){
            System.out.println("Key found at :"+result);
        }
        else{
            System.out.println("Key not found");
        }
        
    }
}

//Find the largest number in the array
import java.util.*;

public class LinearSearch{
    public static int largest(int numbers[],int key){
        for(int i=1;i<numbers.length;i++){
            if(numbers[i]>key){
                key=numbers[i];
            }
        }
        return key;
    }
    public static void main(String args[]){
        int numbers[]={1,2,6,3,5};
        int key=numbers[0];
        int results=largest(numbers,key);
        System.out.println("The largest number in the array is " + results);
    }
}


