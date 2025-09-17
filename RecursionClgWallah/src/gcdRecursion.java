import java.util.Scanner;

public class gcdRecursion {
//    static int gcdResult(int x,int y){
//        if(y==0) return x;
//        return gcdResult(y,x%y);
//    }
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter the dividend :");
//        int x=sc.nextInt();
//        System.out.println("Enter the divisor :");
//        int y=sc.nextInt();
//        System.out.print("RESULT :");
//        System.out.print(gcdResult(x,y));
//    }
    //using iterative way
    static int gcdAns(int x,int y){
        while(x%y!=0){
            int remainder=x%y;
            x=y;
            y=remainder;
        }
        return y;
    }
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the dividend :");
    int x=sc.nextInt();
    System.out.println("Enter the divisor :");
    int y=sc.nextInt();
    System.out.println("ANSWER:");
    System.out.println(gcdAns(x,y));
}

}
