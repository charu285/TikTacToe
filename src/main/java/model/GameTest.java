package model;

public class GameTest {
    public static void main(String[] args) {
        Game game = new Game();

        game.makeMove(0, 0);
        game.makeMove(1,0);
        game.makeMove(0,1);
        game.makeMove(1, 1);
        game.makeMove(1, 1);
        game.makeMove(0, 2);

        System.out.println("Winner: " + game.getWinner());
        System.out.println("Moves: " + game.getMoves());
        System.out.println("Game over: " + game.isGameOver());
        System.out.println("Draw: " + game.isDraw());
        boolean success = game.makeMove(0, 0);
        System.out.println(success);
    }
}
