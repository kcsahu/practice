package com.example.dsa.practice1.dp.robber;

/**
 * You are a professional robber planning to rob houses along a street. Each house has a certain amount of money
 * stashed. All houses at this place are arranged in a circle. That means the first house is the neighbor of the
 * last one. Meanwhile, adjacent houses have a security system connected, and it will automatically contact the
 * police if two adjacent houses were broken into on the same night.
 * <p>
 * Given an integer array nums representing the amount of money of each house, return the maximum amount of money
 * you can rob tonight without alerting the police.
 * <p>
 * Input: nums = [1,2,3,1]
 * Output: 4
 * Explanation: Rob house 1 (money = 1) and then rob house 3 (money = 3).
 * Total amount you can rob = 1 + 3 = 4.
 */
public class HouseRobberII {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 1};
        int result = rob(nums);
        System.out.println(result);

        nums = new int[]{10, 9, 3, 1, 7};
        result = rob(nums);
        System.out.println(result);

        result = rob(new int[]{2, 3, 2});
        System.out.println(result);
    }


    public static int rob(int[] nums) {
        int len = nums.length;
        if (nums == null || len == 0) return 0;
        if(len == 1){
            return nums[0];
        }
        return Math.max(rob_line(0, nums.length, nums), rob_line(1, len-1, nums));
    }
    private static int rob_line(int start, int end, int[] nums){
        int prev =0, best=0;
        for (int i = start; i < end; i++){
            int temp = best;
            best = Math.max(best, prev + nums[i]);
            prev = temp;
        }
        return best;
    }

}
