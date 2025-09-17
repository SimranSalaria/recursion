import java.util.Scanner;

public class printArray {
    static void printArr(int []arr,int idx){
        if(idx==arr.length) return ; // 1 2 3 4
        System.out.println(arr[idx]);
        printArr(arr,idx+1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter total number of elements :");
        int n=sc.nextInt();
        int arr[]=new int [n];
        System.out.println("Enter elements of the array:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Elements of the array are :");
        printArr(arr,0);

    }
}
