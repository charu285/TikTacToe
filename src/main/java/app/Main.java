package app;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Game;
import model.Player;

public class Main extends Application {

    private Game game = new Game();
    private Button[][] buttons = new Button[3][3];
    private Label status = new Label("Player X's turn");

    private void handleMove (int row, int col) {
        if (game.makeMove(row, col)) {
            Player player = game.getCell(row, col);
            buttons[row][col].setText(player.toString());

            if (game.getWinner() != null) {
                status.setText("Player " + game.getWinner() + " wins!");
            } else if (game.isDraw()) {
                status.setText("It's a draw!");
            } else {
                status.setText("Player " + game.getCurrentPlayer() + "'s turn");
            }
        }
    }

    private void restartGame() {
        game.resetGame();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setText("");
            }
        }

        status.setText("Player X's turn");
    }

    @Override
    public void start(Stage stage) throws Exception {
        GridPane grid = new GridPane();

        grid.setAlignment(Pos.CENTER);
        grid.setHgap(5);
        grid.setVgap(5);

        for(int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Button button = new Button();

                button.setPrefSize(100, 100);
                button.setStyle("-fx-font-size: 35px");
                buttons[row][col] = button;

                final int r = row;
                final int c = col;

                button.setOnAction(e -> handleMove(r, c));

                grid.add(button, col, row);
            }
        }

        Button restartButton = new Button("Restart Game");
        restartButton.setOnAction(e -> restartGame());

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(status, grid, restartButton);

        Scene scene = new Scene(root, 450, 500);

        stage.setTitle("TikTakX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}

