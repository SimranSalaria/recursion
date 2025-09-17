import java.util.Scanner;

public class fiboNacci {
    static int fibo(int n){
        if(n==0||n==1) {
            return n;
        }
            return fibo(n-1) + fibo(n-2);
        }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number to find factorial:");
        int n=sc.nextInt();
        System.out.println("Fibonacci series :");
        for(int i=0;i<n;i++) {
            System.out.print(fibo(i)+" ");
        }


    }
}
