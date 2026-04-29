package leetcode;

public class lengthofLastWord {
    public int lengthOfLastWord(String s) {
        int length = 0;
        int i = s.length()-1;

        while (i>=0 && s.charAt(i) == ' '){
            i--;
        }

        while (i >=0 && s.charAt(i)!= ' '){
            length++;
            i--;
        }
        return length;
    }

    public static void main (String[]args){
        String s = "   fly me   to   the moon  ";
        lengthofLastWord ld = new lengthofLastWord();
        System.out.println(ld.lengthOfLastWord(s));
    }
}
