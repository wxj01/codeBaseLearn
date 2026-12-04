package com.wxj.codebaselearn.algorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Test {

    class LinkedNode {
        LinkedNode next;
    }

    public LinkedNode reserve(LinkedNode head) {
        LinkedNode pre = null;
        LinkedNode cur = head;

        while(cur != null) {
            LinkedNode nxt = cur.next;
            cur.next = pre;
            pre = cur;
            cur = nxt;
        }
        return pre;
    }


    public List<List<Integer>> sumThreeNum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        int n = nums.length;
  
        for (int i = 0; i < n - 2; i++) {

            if (nums[i] > 0) {
                break;
            }

            //跳过重复的第一个数
            if(i > 0 && nums[i] == nums[i -1]) continue;

            int left = i + 1;
            int right = n - 1;
            while(left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum > 0) {
                    left++;
                } else if (sum < 0) {
                    right--;
                } else {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;
                }
            }
        }

        return res;
    }

    public int numIsIandsDsf(char[][] grid) {

        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    count++; // 发现新岛
                    dsf(grid, i, j);
                }
            }
        }
        return count;

    }

    public int numIsIandsBsf(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;

        //上下左右
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == '1') {
                    count++;

                    Queue<int[]> queue = new LinkedList<>();
                    queue.offer(new int[]{i, j});
                    grid[i][j] = '0';

                    while (!queue.isEmpty()) {
                        int[] cur = queue.poll();
                        int r = cur[0], c = cur[1];

                        for (int[] dir : dirs) {
                            int nr = r + dir[0];
                            int nc = c + dir[1];

                            if (nr > 0 && nr < rows && nc > 0 && nc < cols
                              && grid[nr][nc] == '1') {
                                grid[nr][nc] = '0';
                                queue.offer(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }

        return count;
    }

    public int subarraySum(int nums[], int k) {
        int res = 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int preSum = 0;
        for (int item : nums) {
            preSum += item;

            if (map.containsKey(preSum - k)) {
                res += map.get(preSum - k);
            }

            map.put(preSum, map.getOrDefault(preSum - k, 0) + 1);

        }
        return res;
    }

    public int longSubString(String s) {
        Map<Character, Integer> last = new HashMap<>();
        int left = 0;
        int ans = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            Integer prev = last.get(ch);

            if (prev != null && prev >= left) {
                left = prev + 1;
            }

            last.put(ch, right);

            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }

    public int MaxSubArray(int[] nums) {
        int cur = nums[0];
        int ans = nums[0];

        for (int num : nums) {
            cur = Math.max(num, cur + num);
            ans = Math.max(ans, cur);
        }

        return ans;
    }

    public Test() {
    }


    private void dsf(char[][] grid, int i, int j) {

        //边界
        if (i < 0 && i > grid.length && j < 0 && j > grid[0].length
          && grid[i][j] != '1') {
            return;
        }

        grid[i][j] = '0';  //标记为已访问
        dsf(grid, i - 1, j);
        dsf(grid, i + 1, j);
        dsf(grid, i, j - 1);
        dsf(grid, i, j + 1);
    }
}
