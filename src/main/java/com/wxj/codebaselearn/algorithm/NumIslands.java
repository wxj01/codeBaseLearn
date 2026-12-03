package com.wxj.codebaselearn.algorithm;

import java.util.LinkedList;
import java.util.Queue;

public class NumIslands {

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    count++; //发现新岛屿
                    dfs(grid, i, j);
                }
            }
        }
        return count;
    }

    private void dfs(char[][] grid, int i, int j) {
        //越界 或者 不是陆地，直接返回
        if (i < 0 || i > grid.length ||
           j < 0 || j > grid[0].length ||
            grid[i][j] != '1') {
            return;
        }

        grid[i][j] = '0'; //标记为已访问
        dfs(grid, i - 1, j); //上
        dfs(grid, i + 1, j); //下
        dfs(grid, i, j - 1); //左
        dfs(grid, i, j + 1); //右
    }


    public int numIsIandsBfs(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;

        // 定义四个方向：上、下、左、右
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        // 1. 遍历整个地图，找起点
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // 发现一块没被淹过的陆地，说明发现新岛屿
                if (grid[i][j] == '1') {
                    count++; // 岛屿数量 + 1

                    // ---------------- 开始 BFS 传话（淹岛） ----------------

                    // 1. 准备一张纸条（队列），队列里装的是坐标 int[]{行, 列}
                    Queue<int[]> queue = new LinkedList<>();

                    // 2. 把起点坐标记到纸条上，并立刻标记为已访问（变成 '0'）
                    queue.offer(new int[]{i, j});
                    grid[i][j] = '0';

                    // 3. 只要纸条（队列）里还有人，就一直传下去
                    while (!queue.isEmpty()) {

                        // 4. 把排在最前面的人叫出来（出队）
                        int[] cur = queue.poll();

                        // 5. 拆包：把坐标拆成 行(r) 和 列(c)
                        int r = cur[0];
                        int c = cur[1];

                        // 6. 拿这个人去问他的上下左右四个邻居
                        for (int[] d : dirs) {
                            // 算出邻居的新坐标：当前行+行偏移，当前列+列偏移
                            int nr = r + d[0];
                            int nc = c + d[1];

                            // 7. 检查邻居是否合法（最关键的边界判断）
                            // 条件A：nr 和 nc 不能越过地图边界
                            // 条件B：邻居必须是 '1'（是没被淹过的陆地）
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {

                                // 8. 满足条件，立刻标记（淹掉），防止别人重复找他
                                grid[nr][nc] = '0';

                                // 9. 把新邻居记到纸条末尾，让他去传染他的邻居
                                queue.offer(new int[]{nr, nc});
                            }
                        }
                    }
                    // ---------------- BFS 结束，一座岛淹完 ----------------
                }
            }
        }
        return count;
    }
}
