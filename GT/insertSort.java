package GT;

import java.util.*;
// leetCode217 -- tối ưu hơn
public class insertSort {
    // insert sort
    public static void main(String[] args) {
        int [] nums = {1,2,3,4};
        Scanner sc = new Scanner(System.in);
        for ( int i = 1; i < nums.length; i ++) {
            int key = nums[i];
            int j = i - 1;
            while ( j >= 0 && nums[j] > key ) {
                nums[j + 1] = nums[j];
                j --;
            }
            nums[j + 1] = key;
        }
        // System.out.println(Arrays.toString(nums));

        // search any value appears : xuất hiện at least twice : ít nhất 2 lần in the array
        boolean test = false;
        for ( int i = 1; i < nums.length; i ++) {
            if (nums[i] == nums[i - 1]){
                test = true;
                break;
            }
        }
        System.out.println(test);


    }
}
