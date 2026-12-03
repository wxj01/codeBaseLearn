package com.wxj.codebaselearn.algorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SumThreeNum {


    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            //排序后最小已大于0，后面不可能凑成0
            if (nums[i] > 0) {
                break;
            }

            //跳过重复的第一个数
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1, right = n - 1;// ⑤ 双指针初始化

            while (left < right) {  // ⑥ 两指针没碰面就继续
                int sum = nums[i] + nums[left] + nums[right];

                if (sum < 0) {
                    left++; // ⑦ 太小，左指针右移
                } else if (sum > 0) {
                    right--; // ⑧ 太大，右指针左移
                } else {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    //跳过重复左指针元素
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    //跳过重复右侧指针元素
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;

                }
            }
        }
        return res;
    }
}
