package leetcode;

import java.util.Arrays;

public class leetcode16 {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int value = nums[0]+nums[1]+nums[2];
        for (int i =0; i< n-2; i++){
            int left = i+1;
            int right = n-1;
            while (left<right){
                int sum = nums[i]+nums[left]+ nums[right];
                if (Math.abs(target-sum)<Math.abs(target-value)){
                    value = sum;
                }
                if(sum == target){
                    return sum;
                }else if (sum<target){
                    left++;
                }else{
                    right--;
                }

            }
        }

        return value;
    }

    public static void main(String[]args){
        leetcode16 lt = new leetcode16();
        int [] nums = {-1,2,1,-4};
        int target = 1;
        System.out.println(lt.threeSumClosest(nums, target));
    }
}
