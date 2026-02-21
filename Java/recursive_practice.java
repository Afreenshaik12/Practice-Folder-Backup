
public class recursive_practice{
    public static void finding(int arr[],int start,int key){
        if(start==arr.length-1){
            if(arr[start]==key){
                System.out.print(start+" ");
            }
            return;
        }
        if(arr[start]!=key){
            finding(arr,start+1,key);
        }
        else{
            System.out.print(start+" ");
            finding(arr,start+1,key);
        }
        return;
    }

    public static void convert_string(int n,String arr[]){
        if(n==0){
            return;
        }

        convert_string(n / 10,arr);
        System.out.print(arr[n % 10] + " ");
        return;
        //sample input for this question.
        // String[] arr={"zero","one","two","three","four","five","six","seven","eight","nine"};
        // convert_string(2018,arr);

    }

    public static int str_length(String str,int count){
        if(str==""){
            System.out.print(count);
        }
        else{
            
        }
    }

    public static void main(String args[]){
        String name='afreen';


    }
}