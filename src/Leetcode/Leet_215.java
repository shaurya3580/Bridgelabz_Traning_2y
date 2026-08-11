package Leetcode;

import java.util.Arrays;

public class Leet_215 {

    public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k];
    }

    public static void main(String[] args) {
        Leet_215 obj = new Leet_215();

        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;

        System.out.println(obj.findKthLargest(nums, k));
    }
}