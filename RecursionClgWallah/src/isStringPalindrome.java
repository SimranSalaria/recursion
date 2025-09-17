import java.util.Scanner;

public class isStringPalindrome {
    static String reversing(String s,int idx){
        if(idx==s.length()) return "";
        String smallAns=reversing(s,idx+1);
        char ch=s.charAt(idx);
        return smallAns+ch;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string :");
        String s=sc.nextLine();
        String rev=reversing(s,0);
        if(rev.equals(s)){
            System.out.printf("%s is Palindrome",s);
        }else{
            System.out.printf("%s is not Palindrome",s);
        }
    }
}
