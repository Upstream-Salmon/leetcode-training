import java.util.ArrayDeque;
import java.util.Queue;

public class Solution {
    /**
     * @param rooms: m x n 2D grid
     * @return: nothing
     */
    public void wallsAndGates(int[][] rooms) {
        // write your code here
        if (rooms == null || rooms.length == 0 || rooms[0].length == 0)
            return;
        Queue<int[]> queue = new ArrayDeque<>();
        int m = rooms.length, n = rooms[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (rooms[i][j] == 0) {
                    queue.add(new int[] {i, j});
                }
            }
        }
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];
            for (int[] dir : directions) {
                int nextR = r + dir[0];
                int nextC = c + dir[1];
                if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n) {
                    if (rooms[nextR][nextC] == Integer.MAX_VALUE) {
                        rooms[nextR][nextC] = rooms[r][c] + 1;
                        queue.add(new int[] {nextR, nextC});
                    }
                }
            }
        }
    }
}
