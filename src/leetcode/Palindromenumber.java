package leetcode;

public class Palindromenumber {

    public boolean isPalindrome(int x) {
        int reversenumber = 0;
        boolean result = false;
        int original = x;

        while (x>0){
            int digit = x%10;
            x = x/10;
             reversenumber = reversenumber*10+digit;
        }

        return original == reversenumber;
    }

    public static void main (String[]args){
        int x = -121;
        Palindromenumber pn = new Palindromenumber();
        System.out.println(pn.isPalindrome(x));
    }
}
