package leetcode;

public class InsertRemove {
    public int searchInsert(int[] nums, int target) {
        for (int i =0; i< nums.length; i++){
            if (nums[i]==target){
                return i;
            } else if (nums[i]>target) {
                return i;
            }
        }
        return nums.length;
    }

    public static void main (String[] args){
        int [] nums = {1,3,5,6};
        int target = 2;
        InsertRemove ir = new InsertRemove();
        System.out.println(ir.searchInsert(nums, target));
    }
}


//Input: nums = [1,3,5,6], target = 5
//Output: 2