import java.util.Scanner;

public class numOfDigits {
    static int totalNum(int n){
        if(n>=0 && n<=9){
            return 1;
        }
        return totalNum(n/10)+1;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number :");
        int n=sc.nextInt();
        System.out.println("Total number digits :");
        System.out.print(totalNum(n));
    }
}
