class Solution {
    public String tictactoe(int[][] moves) {
        int[] rows = new int[3];
        int[] cols = new int[3];
        int diag = 0;
        int antiDiag = 0;

        for (int i = 0; i < moves.length; i++) {
            int r = moves[i][0];
            int c = moves[i][1];
            int delta = (i % 2 == 0) ? 1 : -1; // A ('X') = +1, B ('O') = -1

            rows[r] += delta;
            cols[c] += delta;
            if (r == c) diag += delta;
            if (r + c == 2) antiDiag += delta;

            if (rows[r] == 3 || cols[c] == 3 || diag == 3 || antiDiag == 3) {
                return "A";
            }
            if (rows[r] == -3 || cols[c] == -3 || diag == -3 || antiDiag == -3) {
                return "B";
            }
        }

        return moves.length == 9 ? "Draw" : "Pending";
    }
}