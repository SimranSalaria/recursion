import java.util.Scanner;

public class factorial {
    static int fact(int n){
        if(n==1) return n;
        return fact(n-1)*n;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number to find factorial:");
        int n=sc.nextInt();
        System.out.println("Factorial of "+n+" :"+fact(n));
    }
}

