
public class isTargetPresent {
//    static int findTargetIndex(int arr[],int target,int n,int idx){
//        //base case
//        if(idx>=n) return -1;
//        //self work
//        if(arr[idx]==target)  return idx;
//        //recursive work
//        return findTargetIndex(arr,target,n,idx+1);
//    }
    //to return all the indexes at which target is present
    static void targetIndex(int arr[],int target,int n,int idx){

        if(idx>=n) return ;

        if(arr[idx]==target) {
            System.out.print(idx+",");
        }

         targetIndex(arr,target,n,idx+1);
    }
    public static void main(String[] args) {
        int arr[]={2,3,2,8,2};
        int n=arr.length;
        int target=2;
        System.out.print("The element is found at index : ");
        targetIndex(arr,target,n,0);
    }
}
