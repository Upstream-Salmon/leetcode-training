/*
 * @lc app=leetcode id=48 lang=java
 *
 * [48] Rotate Image
 */

// @lc code=start
class Solution {
    public void rotate(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[0].length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            int left = 0, right = matrix[i].length - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }
}
// @lc code=end
// input
// 1,2,3
// 4,5,6
// 7,8,9

// ex
// 7,4,1
// 8,5,2
// 9,6,3

// i:0 j:1
// i:1
// i:2

// 転置後
// 1,4,7
// 2,5,8
// 3,6,9

// i:0
// left:0, right:2
// temp:1, 0-0:7, 0-2:1

// 7,4,1
// 8,5,2
// 9,6,3