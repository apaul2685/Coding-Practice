package leetcode;

import java.util.ArrayList;
import java.util.List;

public class Plusone {

    public int[] plusOne(int[] digits) {

        for (int i = digits.length-1; i>=0; i--){
            if (digits[i]<9){
                digits[i] = digits[i]+1;
            }else
                digits[i] = 0;
        }

        int [] result = new int[digits.length+1];
        result[0] = 1;
        return result ;
    }

}
