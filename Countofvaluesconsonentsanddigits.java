public class Countofvaluesconsonentsanddigits {
    public static void main(String[] args) {
        String str="java123Hello";
        int vowels=0;
        int consonents = 0;
        int Digits = 0;
        int other =0;
        for(int i = 0;i<str.length();i++){
            char ch = str.charAt(i);
            if(Character.isLetter(ch)){
                if("aeiouAEIOU".indexOf(ch)>=0){
                    vowels++;
                }else consonents++;
            }else if (Character.isDigit(ch)){
                Digits++;
            }
                else other++;
            }
        } 
    }

