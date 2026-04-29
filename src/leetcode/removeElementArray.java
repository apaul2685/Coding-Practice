package leetcode;

public class removeElementArray {
    public int removeElement(int[] nums, int val) {
        int k = 0;
        for (int i = 0; i< nums.length; i++){
            if (nums[i] != val){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }

    public static void main (String [] args){
        int [] nums = {0,2,3,3,5,4,3,5,6,3,2};
        int val = 3;
        removeElementArray re = new removeElementArray();
        System.out.println(re.removeElement(nums, val));
    }
}
