import java.util.*;

public class practice{

    public static void is_prime(int n){
        for(int i=2;i<n;i++){
            if(n%i==0){
                System.out.print("not a prime number");
                return;
            }
        }
        System.out.print("it is a prime number.");
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // is_prime(n);
        //should be written in main function to get the output
    }

    public static void prime_range_non_optimized(int n){//time complexity O(n^2)
        for(int i=2;i<=n;i++){
            int count=0;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    count+=1;
                    break;
                }
            }
            if(count!=1){
                System.out.print(i+" ");
            }
            
        }
    }

    public static void prime_range_optimized(int n){//time complexity O(nsqrtn)
        for(int i=2;i<=n;i++){
            boolean is_prime_num=true;
            for(int j=2;j * j<=i;j++){
                if(i%j==0){
                    is_prime_num=false;
                }

            }
            if (is_prime_num){
                System.out.print(i+" ");
            }
        }
    }

    public static int factorial_without_recursion(int n){
        int product=1;
        for(int i=n;i>=1;i--){
            product*=i;
        }
        return product;
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // System.out.print(factorial_without_recursion(n)+" is the factorial of the number"+n);
    }

    public static int factorial_with_recursion(int n){
        if(n==1 || n==0){
            return 1;
        }
        return n*factorial_with_recursion(n-1);
    }

    public static int binomial_coefficient(int n,int r){
        int co_eff=(factorial_with_recursion(n))/((factorial_with_recursion(r))*(factorial_with_recursion(n-r)));
        return co_eff;
        //Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // System.out.print(binomial_coefficient(n,2));

    }

    public static void bin_dec(int bin){
        int pow=0;
        int decimal=0;
        int my_num=bin;
        while(bin>0){
            int last_digit=bin%10;
            System.out.print(last_digit+" ");
            decimal = decimal + (int)(last_digit * Math.pow(2,pow));
            pow++;
            bin=bin/10; 
        }
        System.out.print(decimal+"is the decimal of "+ my_num);
        // int bin=101;
        // bin_dec(bin);
    }

    public static void dec_bin(int n){
        int my_num=n;
        int pow=0;
        int bin=0;
        while(n>0){
            bin=bin + (int)((n % 2)*Math.pow(10,pow));
            pow++;
            n=n/2;
        }
        System.out.println("the binary number of the decimal "+my_num +" is "+bin);
        // int n=15;
        // dec_bin(n);
    }

    public static void star(int r){
        for(int i=1;i<=r;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        //star(4);
    }

    public static void inverted_star(int r){
        for(int i=r;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
            // inverted_star(4);
        }
    }

    public static void half_pyramid(int r){
        for(int i=1;i<=r;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        // half_pyramid(4);
    }

    public static void character_patter(int n){
        int ch='A';
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print((char)ch+" ");
                ch++;
            }
            System.out.println();
        }
        // character_patter(4);
    }

    public static void hollow_rectangle(int r){
        for(int i=1;i<=r;i++){
            for(int j=1;j<=r+1;j++){
                if(i==1 || i==r || j==1 || j==r+1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        // hollow_rectangle(4);
    }

    public static void inverted_half_pyramid(int r){
        for(int i=1;i<=r;i++){
            for(int j=1;j<=r-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        // inverted_half_pyramid(4);
    }

    public static void inverted_half_pyramid_numbers(int n){
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        // inverted_half_pyramid_numbers(5);
    }

    public static void floyd_triangle(int n){
        int num=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
        // floyd_triangle(5);
    }

    public static void zero_one(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    

    public static void main(String args[]){
        zero_one(5);



    }
}