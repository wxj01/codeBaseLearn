package com.wxj.codebaselearn.algorithm;

import java.util.HashMap;
import java.util.Map;

/**
 * 右指针探路，左指针补救：撞重复了就把左边挤出去。

 小本本记位置：知道字符上次在哪，左指针能一步跳到位。

 跳之前先看它还在不在框里：last[ch] >= left 才跳，否则别动。
 */
public class LengthOfLongestSubstringUnicode {

    public int lengthOfLongestSubstringUnicode(String s) {
        //key = 字符，value = 该字符最近一次出现的下标
        Map<Character, Integer> last = new HashMap<>();
        int left = 0; //窗口左边界
        int  ans = 0; //最长无重复子串长度

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            //取出该字符上次出现的位置，没有出现则为null
            Integer prev =  last.get(ch);
            //pre != null: 出现过；prev >= left；且还在当前窗口中，真重复
            // 若prev < left, 说明上次出现已经在窗口外，不需要移动left
            if( prev != null && prev >= left) {
                //左边界跳到重复字符的下一位
                left = prev + 1;
            }
            //更新该字符最近出现的位置
            last.put(ch, right);
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }


    public int test(String s) {
        Map<Character, Integer> last = new HashMap<>();
        int left =0;
        int ans = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            Integer pre = last.get(ch);
            if(pre != null && pre >= left) {
                left = pre + 1;
            }

            last.put(ch,right);
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}
