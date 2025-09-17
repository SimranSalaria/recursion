import java.util.Scanner;
//to print k multiples of a number
public class multiplesOfNum {
    static void multiples(int n,int k){
        if(k==0) return;
        multiples(n,k-1);
        System.out.println(n*k);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number:");
        int n=sc.nextInt();
        System.out.println("Enter the number of total multiples:");

        int k=sc.nextInt();
        System.out.println("multiples are:");
        multiples(n,k);
    }
}
