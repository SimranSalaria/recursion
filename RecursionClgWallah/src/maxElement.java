import java.util.Scanner;

public class maxElement {
    static int maxEle(int []arr,int idx){
        if(idx==arr.length-1){
            return arr[idx];
        }
        int smallAns=maxEle(arr,idx+1);
        return Math.max(smallAns,arr[idx]);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter total number of the elements");
        int n=sc.nextInt();
        int arr[]=new int [n];
        System.out.println("Enter elements of the array ");
        for(int i= 0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Maximum element is :");
            System.out.println(maxEle(arr,0));
        }
    }

