import java.util.Scanner;
//abc -> cba
public class reverseString {
    static String reverseStr(String s,int idx ){
        if(idx==s.length()) return " ";
        String smallAns=reverseStr(s,idx+1);//using substring String ans=reverseStr(s.substring(1));
        char ch=s.charAt(idx);//s.charAt(0);
        return smallAns+ch;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string :");
        String s=sc.nextLine();
        System.out.println("After reversing :");
        System.out.println(reverseStr(s,0));

    }
}
