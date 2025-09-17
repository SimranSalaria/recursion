import java.util.Scanner;

public class sumOfDigits {
    //123=6
    static int sumDigits(int n){
        if(n>=0 && n<=9) return n;
        return sumDigits(n/10)+n%10;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enters number to find :");
        int n=sc.nextInt();
        System.out.println("Sum of the digits :");
        System.out.println(sumDigits(n));


    }
}
