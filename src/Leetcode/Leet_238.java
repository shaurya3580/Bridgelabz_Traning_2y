
package Leetcode;

public class Leet_238 {

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }

        int left = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] = answer[i] * left;
            left = left * nums[i];
        }

        return answer;
    }

    public static void main(String[] args) {
        Leet_238 obj = new Leet_238();

        int[] nums = {1, 2, 3, 4};
        int[] result = obj.productExceptSelf(nums);

        System.out.println(java.util.Arrays.toString(result)); // [24,12,8,6]
    }
}