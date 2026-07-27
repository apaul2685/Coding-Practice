package leetcode;


public class longestPalindrome {

    public String longestPalindrome(String s){
        String newstr = "";
        if (s.length()/2 == 0){
            int left = s.length()%2-1;
            int right = left+2;
            char [] s1 = s.toCharArray();

            while (left>=0 && right < s.length()-1 && s1[left]==s1[right]){
                newstr = s.substring(left, right+1);
                left--;
                right++;
            }
        }
        return newstr;
    }
}

// abaabd

