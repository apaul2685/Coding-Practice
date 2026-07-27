package Hexaware_practice;

public class lowertoupper {

    public static void main (String [] args){
        String str = "hExAwarE";
        String output = str.toLowerCase();
        System.out.println(lowertoupper.togglecase(str));
        System.out.println(output);
    }
    public static String togglecase (String input){

        StringBuilder result = new StringBuilder();

        for (char ch : input.toCharArray()){
            if (Character.isUpperCase(ch)){
                result.append(Character.toLowerCase(ch));
            } else if (Character.isLowerCase(ch)) {
                result.append(Character.toUpperCase(ch));
            }else result.append(ch);
        }
        return result.toString();
    }
}
