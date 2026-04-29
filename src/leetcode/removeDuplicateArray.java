package leetcode;

public class removeDuplicateArray {

    public int removeDuplicates(int[] nums) {

        int k = 1;
        for (int i =0; i< nums.length; i++){
            if (nums[i]!=nums[k-1]){
                nums[k] = nums [i];
                k++;
            }
        }
        return k;
    }

    public static void main (String [] args){
        int [] nums = {0,0,0,1,1,3,4,5,5,6};
        removeDuplicateArray rd = new removeDuplicateArray();
        System.out.println(rd.removeDuplicates(nums));
    }
}
