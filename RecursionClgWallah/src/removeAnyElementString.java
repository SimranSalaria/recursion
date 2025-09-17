import java.util.Scanner;

public class removeAnyElementString {
    //to remove a specific element from a string (absad)=(bsd)
    static String removeElement(String s,int idx){
        //base case
        if(idx==s.length()) return " ";
        //recursive work
        String smallAns=removeElement(s,idx+1);
        char ch=s.charAt(idx);
        //self work
        if(ch!='a'){
            return ch+smallAns;//liner tym operation
        }else{
            return smallAns;
        }

    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the string :");
        String s=sc.nextLine();
        System.out.println("RESULT:");
        System.out.println(removeElement(s,0));
    }
}
