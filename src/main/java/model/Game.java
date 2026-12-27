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

    private void switchPlayer() {
        if (currentPlayer == Player.X) {
            currentPlayer = Player.O;
        } else {
            currentPlayer = Player.X;
        }
    }

    private boolean checkWinner() {
        for (int i = 0; i < 3; i++) {
            // check horizontal
            if (board[i][0] == currentPlayer &&
                    board[i][1] == currentPlayer &&
                    board[i][2] == currentPlayer) {
                return true;
            }
            // check vertical
            if (board[0][i] == currentPlayer &&
                    board[1][i] == currentPlayer &&
                    board[2][i] == currentPlayer) {
                return true;
            }
        }
            // check first diagonal
            if (board[0][0] == currentPlayer &&
                    board[1][1] == currentPlayer &&
                    board[2][2] == currentPlayer) {
                return true;
            }

            // check second diagonal
            if (board[0][2] == currentPlayer &&
                board[1][1] == currentPlayer &&
                board[2][0] == currentPlayer) {
                return true;
            }

            return false;
    }

    public boolean isDraw() {
        return moves == 9 && winner == null;
    }

    public boolean isGameOver() {
        return winner != null || moves == 9;
    }

    public boolean makeMove(int row, int col) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            return false;
        }

        if (board[row][col] != null || isGameOver()) {
            return false;
        }

        board[row][col] = currentPlayer;
        moves++;

        if (checkWinner()) {
            winner = currentPlayer;
        } else if (moves < 9) {
            switchPlayer();
        }

        return true;
    }

    public void resetGame() {
        board = new Player[3][3];
        currentPlayer = Player.X;
        winner = null;
        moves = 0;
    }
}

