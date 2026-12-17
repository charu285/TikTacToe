package model;

public class Game {
    private Player[][] board;
    private Player currentPlayer;
    private Player winner;
    private int moves;

    public Game() {
        board = new Player[3][3];
        currentPlayer = Player.X;
        winner = null;
        moves = 0;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Player getWinner() {
        return winner;
    }

    public int getMoves() {
        return moves;
    }

    public Player getCell(int row, int col) {
        return board[row][col];
    }
}
