package leetcode;

import java.lang.reflect.Array;
import java.util.Arrays;

public class longestCommonPrefix {
    public String longestCommonPrefix(String [] strs){
/*
        String prefix = strs[0];
        for (int i =1; i< strs.length;i++){
            while (strs[i].indexOf(prefix)!=0){
                prefix = prefix.substring(0,prefix.length()-1);
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix; */

        Arrays.sort(strs);

        String first = strs[0];
        String last = strs[strs.length-1];


        int i = 0;
        while (i<first.length() && first.charAt(i) == last.charAt(i)){
            i++;

        }
        return first.substring(0,i);
    }

    public static void main (String[] args){
        String strs[] = {"flower", "flock", "float"};
        longestCommonPrefix lcf = new longestCommonPrefix();
        String result = lcf.longestCommonPrefix(strs);
        System.out.println("Longest Common Prefix: " + result);
    }

}
