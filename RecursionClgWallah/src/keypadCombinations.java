public class keypadCombinations {
    static void combinations(String s,String keypad[],String currAns){
        if(s.length()==0){
            System.out.print(currAns+" ");

            return;
        }
        int ch=s.charAt(0)-'0';//2
        String currChoices=keypad[ch]; // a b c
        for(int i=0;i<currChoices.length();i++){
            combinations(s.substring(1),keypad,currAns+currChoices.charAt(i));
        }
    }
    public static void main(String[] args) {
        String s="23";
        String keypad[]={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        combinations(s,keypad,"");
    }
}
