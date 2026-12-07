class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int r = 0; r < 9; ++r) {
            HashSet<Character> seen = new HashSet<>();
            for (int i = 0; i < 9; ++i) {
                if (board[r][i] == '.') continue;
                boolean isValid = seen.add(board[r][i]);
                if (!isValid) return false;
            }
        }

        for (int c = 0; c < 9; ++c) {
            HashSet<Character> seen = new HashSet<>();
            for (int i = 0; i < 9; ++i) {
                if (board[i][c] == '.') continue;
                boolean isValid = seen.add(board[i][c]);
                if (!isValid) return false;
            }
        }

        for (int square = 0; square < 9; ++square) {
            HashSet<Character> seen = new HashSet<>();
            int col = (square % 3) * 3;
            int row = (square / 3) * 3;
            for (int r = 0; r < 3; ++r) {
                for (int c = 0; c < 3; ++c) {
                    char cur = board[r + row][c + col];
                    if (cur == '.') continue;
                    boolean isValid = seen.add(cur);
                    if (!isValid) return false;
                }
            }
        }

        return true;
    }
}
