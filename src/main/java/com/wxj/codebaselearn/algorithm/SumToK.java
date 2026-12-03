package com.wxj.codebaselearn.algorithm;

import java.util.HashMap;
import java.util.Map;

public class SumToK {

    public static void main(String[] args) {

    }

    public static int[] twoSum(int[] nums, int target) {
        //创建HashMap ，用于存储 值 -》 索引
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];
            // 1.先查 map 中 是否已经存在目标差值
            if (map.containsKey(complement)) {
                // 找到目标，直接返回，map 中的索引一定在 i 之前
                return new int[]{map.get(complement), i};
            }

            //2.如果没有找到，把当前元素及索引放入map中
            map.put(nums[i],i);
        }
        return new int[0];
    }
}
