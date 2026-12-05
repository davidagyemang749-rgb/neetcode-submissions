class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character> rows = new HashSet<>();
        HashSet<Character> cols = new HashSet<>();
        HashSet<Character> squares = new HashSet<>();

         for(int i = 0; i < board.length; i++) {
            rows.clear();
            for(int j = 0; j < board[i].length; j++) {
                if(board[i][j] == '.') continue;

                if(!rows.add(board[i][j])) return false;

            }
         }

         for(int j = 0; j < board.length; j++) {
            cols.clear();
            for(int i = 0; i < board.length; i++) {
                if(board[i][j] == '.') continue;

                if(!cols.add(board[i][j])) return false;
            }
         }

         for(int i = 0; i < board.length; i += 3) {
            for(int j = 0; j < board.length; j += 3) {
                squares.clear();

                for(int r = i; r < i + 3; r++) {
                    for(int c = j; c < j+ 3; c++) {
                        if(board[r][c] == '.') continue;

                if(!squares.add(board[r][c])) return false;
                    }
                }
                
            }
         }
         return true;
    }
}
