public class subsetSum {
    static void sumOfSubsets(int arr[],int n,int idx,int sum){
        if(idx>=n){
            System.out.println(sum);
            return;
        }
        sumOfSubsets(arr,n,idx+1,sum+arr[idx]);
        sumOfSubsets(arr,n,idx+1,sum);
    }
    public static void main(String[] args) {
        int arr[]={2,4,5};
        int n=arr.length;
        sumOfSubsets(arr,n,0,0);
    }
}
