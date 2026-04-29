package leetcode;

public class maxwater {

        public int maxArea(int[] height) {
            int maxwater = 0;
            int left = 0;
            int right = height.length-1;

            while (left < right){
                int w = right - left;
                int h = Math.min(height[left],height[right]);
                int water = w*h;

                maxwater = Math.max(water, maxwater);

                if(height[left]<height[right]){
                    left++;
                }else right --;
            }

            return maxwater;



        }
        public static void main (String[]args){
            int [] height = {1,8,6,2,5,4,8,3,7};
            maxwater water = new maxwater();
            System.out.println(water.maxArea(height));
        }
    }

