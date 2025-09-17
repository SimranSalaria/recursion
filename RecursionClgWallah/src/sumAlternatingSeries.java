import java.util.Scanner;
//1-2+3-4+5->(5) =3
public class sumAlternatingSeries {
    static int sumAlterSeries(int n ){
        if(n==0){
            return 0;
        }
        if(n%2==0){
            return sumAlterSeries(n-1)-n;
        }
        return sumAlterSeries(n-1)+n;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the total number of element :");
        int n=sc.nextInt();
        System.out.println("Sum of the series :");
        System.out.println(sumAlterSeries(n));
    }

}
