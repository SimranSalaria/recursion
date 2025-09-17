import java.util.Scanner;
//time complexity o(q)
public class powerFun1 {
    static int power(int p,int q){
        if(q==0) return 1;
        return power(p,q-1)*p;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the base number:");
        int p=sc.nextInt();
        System.out.println("Enter the power :");
        int q=sc.nextInt();
        System.out.println("Result :");
        System.out.println(power(p,q));
    }
}
