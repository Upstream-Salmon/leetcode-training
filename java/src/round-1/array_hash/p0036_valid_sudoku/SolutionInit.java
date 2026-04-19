package array_hash.p0036_valid_sudoku;

import java.util.HashSet;

public class SolutionInit {
    public boolean isValidSudoku(char[][] board) {
        if (board == null || board.length != 9)
            return false;
        for (int i = 0; i < board.length; i++) {
            HashSet<Character> rawSet = new HashSet<>(board[i].length);
            for (int j = 0; j < board[i].length; j++) {
                char val = board[i][j];
                if (val == '.')
                    continue;
                if (!rawSet.add(val))
                    return false;
            }
        }
        for (int i = 0; i < board.length; i++) {
            HashSet<Character> colSet = new HashSet<>(board.length);
            for (int j = 0; j < board.length; j++) {
                char val = board[j][i];
                if (val == '.')
                    continue;
                if (!colSet.add(val))
                    return false;
            }
        }
        for (int rawOffset = 0; rawOffset < 9; rawOffset += 3) {
            for (int colOffSet = 0; colOffSet < 9; colOffSet += 3) {
                HashSet<Character> boxSet = new HashSet<>();
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        char val = board[rawOffset + i][colOffSet + j];
                        if (val == '.')
                            continue;
                        if (!boxSet.add(val))
                            return false;
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        SolutionInit sol = new SolutionInit();
        char[][] board = {{'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'},};
        boolean result = sol.isValidSudoku(board);
        System.out.println(result);
    }
}
