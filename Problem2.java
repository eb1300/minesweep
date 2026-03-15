import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Problem2 {
    /**
     * determines whether a move is valid on the given board
     *
     * @param board game board
     * @param row row of the move
     * @param col column of move
     * @return true if move is within bounds, false otherwise
     */
    private static boolean isValidMove(char[][] board, int row, int col) {
        if (row >= 0 && row < board.length && col >= 0 && col < board[0].length){
            return true;
        } else
            return false;

    }

    /**
     * lists all immediate neighbors to a cell
     *
     * @param board game board
     * @param row row of board
     * @param col column of board
     * @return list of all immediate neighbors
     */
    private static List<int[]> getValidNeighbors(char[][] board, int row, int col) {
        List<int[]> nList = new ArrayList<>();
        for (int di = -1; di <= 1; di++) {
            for (int dj = -1; dj <= 1; dj++) {
                if (di == 0 && dj == 0)
                    continue;
                int ni = row + di;
                int nj = col + dj;
                if (isValidMove(board, ni, nj)){
                    nList.add(new int[]{ni, nj});
                }


            }

        }
        return nList;

    }

    /**
     * finds all neighbors that aren't mines
     *
     * @param board game board
     * @param row row of target cell
     * @param col col of target cell
     * @return list of all cords of non mine neighbors
     */
    private static List<int[]> getNonMineNeighbors(char[][] board, int row, int col){
        List<int[]> neighborList = getValidNeighbors(board, row, col);
        List<int[]> noBomb = new ArrayList<>();
        for (int[] neighbor : neighborList){
            int ni = neighbor[0];
            int nj = neighbor[1];
            if (board[ni][nj] == '-'){
                noBomb.add(new int[]{ni, nj});
            }

        }
        return noBomb;

    }
    /**
     * finds all neighbors that are mines
     *
     * @param board game board
     * @param row row of target cell
     * @param col col of target cell
     * @return list of all cords of mine neighbors
     */
    private static List<int[]> getMineNeighbors(char[][] board, int row, int col){
        List<int[]> neighborList = getValidNeighbors(board, row, col);
        List<int[]> yesBomb = new ArrayList<>();
        for (int[] neighbor : neighborList){
            int ni = neighbor[0];
            int nj = neighbor[1];
            if (board[ni][nj] == 'B'){
                yesBomb.add(new int[]{ni, nj});
            }

        }
        return yesBomb;
    }

    /**
     * finds all mines adjacent to the given cell in form of (row, col)
     *
     * @param board game board
     * @param row row of target cell
     * @param col column of target cell
     * @return number of adjacent mines
     */
    private static int countAdjacentMines(char[][] board, int row, int col){
        return getMineNeighbors(board, row, col).size();

    }

    /**
     * reveals all non mine positions that are neighbors of the given cell
     *
     * @param board game board
     * @param row row of target cell
     * @param col col of target cell
     */
    private static void reveal(char[][] board, int row, int col){
        if (isValidMove(board, row, col) && board[row][col] == '-'){
            int adjMines = countAdjacentMines(board, row, col);
            if (adjMines != 0){
                board[row][col] = (char)('0' + adjMines);
            } else {
                board[row][col] = '0';
                for (int[] neighbor : getNonMineNeighbors(board, row, col)){
                    reveal(board, neighbor[0], neighbor[1]);
                }
            }
        }

    }

    /**
     * creates a board of N rows and M columns with B mines placed randomly
     *          bombs are 'B's and non bombs are '-'s
     *
     * @param N number of rows
     * @param M number of columns
     * @param B number of mines
     * @return generated board
     */
    private static char[][] makeBoard(int N, int M, int B){
        char[][] board = new char[N][M];
        List<int[]> squares = new ArrayList<>();
        for (int i = 0; i < N; i++){
            for (int j = 0; j < M; j++){
                board[i][j] = '-';
                squares.add(new int[]{i,j});
            }
        }
        Collections.shuffle(squares);
        for (int i = 0; i < B; i++){
            board[squares.get(i)[0]][squares.get(i)[1]] = 'B';

        }
        return board;
    }


    /**
     * tries to play the move at the given position on the board
     *      if position is a mine, returns null
     *      if not a mine, reveals position and updates the board
     *
     * @param board game board
     * @param row row of move
     * @param col column of move
     * @return updated board or null
     */
    public static char[][] play(char[][] board, int row, int col){
        if (board[row][col] == 'B'){
            return null;
        } else {
            reveal(board, row, col);

        }
        return board;

    }
}
