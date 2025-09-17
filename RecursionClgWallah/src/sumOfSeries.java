import java.util.Scanner;
// sum of n natural number
public class sumOfSeries {
    static int sumSeries(int n){
        if(n==0) return 0;
       return sumSeries(n-1)+n;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of the elements :");
        int n=sc.nextInt();
        System.out.println(sumSeries(n));
    }
}
          