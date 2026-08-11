package Leetcode;

import java.util.ArrayList;
import java.util.Arrays;

public class leet_1389 {
    public static int[] createTargetArray(int[] nums, int[] index) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            list.add(index[i], nums[i]);
        }
        int target[] = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            target[i] = list.get(i);
        }
        return target;


    }
    public static void main(String[] args) {
        int index[] = {0, 1, 2, 3, 0};
        int[] nums = new int[2];
        int target[] = createTargetArray(nums, index);
        System.out.println(Arrays.toString(index));
    }
}