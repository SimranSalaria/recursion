import java.util.Scanner;

public class sumElements {
    static int sumArray(int arr[],int idx){
        //base case
        if(idx==arr.length){
            return 0;
        }
        int smallAns=sumArray(arr,idx+1);
        return smallAns+arr[idx];
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter total elements :");
        int n=sc.nextInt();
        int arr[]=new int [n];
        System.out.println("Enter elements of array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("SUM :");
        System.out.println(sumArray(arr,0));
    }
}
