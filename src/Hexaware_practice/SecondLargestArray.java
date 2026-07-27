package Hexaware_practice;

public class SecondLargestArray {

    public static void main (String[]args){
        int [] arr = {2, 7, 3, 4, 5, 8};

        if (arr.length<2){
            throw new IllegalArgumentException("array should have atlease 2 numbers");
        }

        int largest = Integer.MIN_VALUE;
        int secondlargest = Integer.MIN_VALUE;

        for (int num : arr){
            if (num > largest){
                secondlargest = largest;
                largest = num;
            } else if (num>secondlargest && num !=largest) {
                secondlargest = num;
            }
        }

        if (secondlargest == Integer.MIN_VALUE) {
            throw new RuntimeException("No 2nd largest found (all elements are equal)!");
        }
        System.out.println(secondlargest);
    }
}
