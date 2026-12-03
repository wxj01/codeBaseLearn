package com.wxj.codebaselearn.algorithm;

public class MaxSubArray {

//    public int maxSubArray(int[] nums) {
//        int cur = nums[0]; //以当前元素结尾的最大子数组和
//        int ans = nums[0]; //全局最大子数组和
//
//        for (int i = 0; i < nums.length; i++) {
//            cur = Math.max(nums[i], cur + nums[i]);
//            ans = Math.max(ans, cur);
//        }
//
//        return ans;
//    }

    public int maxSubArray(int[] nums) {
        int cur = nums[0];
        int ans = nums[0];

        for (int num : nums) {
            cur = Math.max(num , cur + num);
            ans = Math.max(ans,cur);
        }

        return ans;
    }

    public static void main(String[] args) {
        MaxSubArray subArray =  new MaxSubArray();
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(subArray.maxSubArray(nums));
    }
}

