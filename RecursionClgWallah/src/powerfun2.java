import java.util.Scanner;
//time complexity o(log q)
public class powerfun2 {
    static int power(int p,int q){
        if(q==0) return 1;
        int smallAns=power(p,q/2);
        if(q%2==0){
            return smallAns*smallAns;
        }
        return p*smallAns*smallAns;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the base number:");
        int p=sc.nextInt();
        System.out.println("Enter the power:");
        int q=sc.nextInt();
        System.out.println("RESULT :");
        System.out.println(power(p,q));
    }
}
