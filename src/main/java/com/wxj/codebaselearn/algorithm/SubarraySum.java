package com.wxj.codebaselearn.algorithm;

import java.util.HashMap;
import java.util.Map;

public class SubarraySum {

    public static void main(String[] args) {
        int nums[] = {1, 2, 3};
        //        int res = subarraySum(nums, 2);
        //        int res = subarraySumBetter(nums, 3);
        int res = subarraySum2(nums, 3);
        System.out.println(res);
    }

    public static int subarraySum(int[] nums, int k) {
        int res = 0;

        for (int left = 0; left < nums.length; left++) {
            int resSum = 0;
            for (int right = left; right < nums.length; right++) {
                resSum += nums[right];
            }
            if (resSum == k) {
                res++;
            }
        }

        return res;
    }

    public static int subarraySumBetter(int[] nums, int k) {
        int res = 0, currentTarget = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int i = 0; i < nums.length; i++) {
            currentTarget += nums[i];

            if (map.containsKey(currentTarget - k)) {
                res += map.get(currentTarget - k);
            }
            map.put(currentTarget, map.getOrDefault(currentTarget, 0) + 1);
        }

        return res;
    }

    public static int subarraySum1(int[] nums, int k) {
        // Map 用来存：<前缀和, 这个前缀和出现的次数>
        // 非常重要：初始化 put(0, 1)
        // 意思是：在数组还没开始遍历前，前缀和为 0 的情况出现过 1 次
        // 这是为了处理“从数组第一个元素开始一直加到当前”恰好等于 k 的情况
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int count = 0;      // 记录符合条件的子数组个数
        int preSum = 0;     // 当前的前缀和

        for (int num : nums) {
            preSum += num;  // 计算当前前缀和

            // ① 先查：我们需要找的“另一半”是 (preSum - k)
            // 如果小本本上记录过这个另一半，说明找到了连续子数组，把次数加上
            if (map.containsKey(preSum - k)) {
                count += map.get(preSum - k);
            }

            // ② 后存：把当前的前缀和存进小本本，出现过几次就加几次
            // (如果没有出现过，就是 1；如果之前出现过，就在原基础上 +1)
            map.put(preSum, map.getOrDefault(preSum, 0) + 1);
        }

        return count;
    }

    public static int subarraySum2(int nums[], int k) {

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int count = 0;
        int preSum = 0;

        for (int num : nums) {

            preSum += num;
            if (map.containsKey(preSum - k)) {
                count += map.get(preSum - k);
            }

            map.put(preSum, map.getOrDefault(preSum - k, 0) + 1);
        }
        return count;
    }

}
