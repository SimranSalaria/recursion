public class gaveTarget {

    static boolean isTargetPresent(int arr[],int target,int n,int idx){
        if(idx>=n){
            return false;
        }
        if(arr[idx]==target){
            return true;
        }
        return isTargetPresent(arr,target,n,idx+1);
    }
    public static void main(String[] args) {
        int arr[]={1,4,6,7,3,2};
        int n=arr.length;
        int target =4;
        if(isTargetPresent(arr,target,n,0)){
            System.out.println("FOUND");
        }else{
            System.out.println("NOT FOUND");
        }

    }
}
