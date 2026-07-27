package leetcode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class leetcode17 {

    public List<String> letterCombinations(String digits){

        if (digits == null || digits.isEmpty()){
            return new ArrayList<>();
        }
        HashMap <Character, String> map = new HashMap<>();
        map.put('2',"abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        List<String> result = new ArrayList<>();
        result.add("");

        for (char digit : digits.toCharArray()){
            String letters = map.get(digit);
            System.out.println(letters);
            List<String> newResult = new ArrayList<>();

            for(String combo : result){
                for (char c : letters.toCharArray()){
                    newResult.add(combo+c);
                }

            }

            result = newResult;

        }

        return result;
    }

    public static void main(String[]args){
        String digits = "78";
        leetcode17 l17 = new leetcode17();
        System.out.println(l17.letterCombinations(digits));
    }
}
