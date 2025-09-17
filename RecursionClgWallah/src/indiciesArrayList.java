import java.util.ArrayList;

public class indiciesArrayList {
   static ArrayList<Integer>allIndex(int arr[],int target,int n,int idx){
       //base case
        if(idx>=n) return new ArrayList<Integer>();

        ArrayList<Integer> ans=new ArrayList<>();
        //self work
        if(arr[idx]==target){
            ans.add(idx);
        }
        //recursive work
        ArrayList<Integer> smallAns =allIndex(arr,target,n,idx+1);
        ans.addAll(smallAns);
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={2,4,5,2,2,6};
        int n=arr.length;
        int target=2;
        ArrayList<Integer>ans=allIndex(arr,target,n,0);
        for(Integer i:ans){
            System.out.println(i);
        }
    }
}
