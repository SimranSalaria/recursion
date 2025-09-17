import java.util.Scanner;
//using substring method (break teh string)....without using idx parameter
public class removeElementSubstring {
        static String removeTheElement(String s){
            if(s.length()==0) return " ";
            //recursive work
            String smallAns=removeTheElement(s.substring(1));
            char currentChar=s.charAt(0);
            if(currentChar!='a'){
                return currentChar+smallAns;
            }
            return smallAns;
        }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the string :");
        String s=sc.nextLine();
        System.out.println("Result :");
        System.out.println(removeTheElement(s));

    }
}
