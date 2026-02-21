import java.util.*;

public class Sorting{
    public static void main(String args[]){
        int num[][] = { {1,4,9},{11,4,3},{2,2,3} };
        int sum=0;
        for(int i=0;i<num.length;i++){
            for(int j=0;j<num[0].length;j++){
                if(i==1){
                    sum+=num[i][j];
                }
                else{
                    sum+=0;
                }
            }
        }
        System.out.print(sum);
    }

}