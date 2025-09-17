public class subsequences {
    public static void printSubsequences(String s,String currAnswer){
        //base case
        if(s.length()==0){
            System.out.println(currAnswer);
            return;
        }
        char currChar = s.charAt(0);
        String remString=s.substring(1);

        //if character wants to add in the currAnswer
        printSubsequences(remString,currAnswer+currChar);

        //if character does not want to add in the currAnswer
        printSubsequences(remString,currAnswer);


    }
    public static void main(String[] args) {
        String s="abc";
        printSubsequences(s,"");
    }
}
