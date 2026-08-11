
package Leetcode;

import java.util.Arrays;

public class Leet_414 {

    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int count = 1;
        for (int i = nums.length - 1; i > 0; i--) {
            if (nums[i] != nums[i - 1]) {
                count++;
            }
            if (count == 3) {
                return nums[i - 1];
            }
        }
        return nums[nums.length - 1];
    }

    public static void main(String[] args) {
        Leet_414 obj = new Leet_414();
        int[] nums = {3, 2, 1};
        System.out.println(obj.thirdMax(nums)); // 1
    }
}