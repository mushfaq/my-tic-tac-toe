package mshfq.kn.tictactoe.ui;

import mshfq.kn.tictactoe.engine.Game;
import mshfq.kn.tictactoe.engine.Player;
import mshfq.kn.tictactoe.engine.Board;

import java.util.Scanner;

public class GameConsole {
    private final Scanner scanner;

    public GameConsole() {
        this.scanner = new Scanner(System.in);
    }

    public void startGame() {
        System.out.println("Welcome to Tic Tac Toe!");

        // Get board size
        int boardSize = getBoardSize();

        // Get player names
        System.out.print("Enter name for Player 1 (X): ");
        String player1Name = scanner.nextLine();
        System.out.print("Enter name for Player 2 (O): ");
        String player2Name = scanner.nextLine();

        // Create game
        Player player1 = new Player(player1Name, 'X');
        Player player2 = new Player(player2Name, 'O');
        Game game = new Game(boardSize, player1, player2);

        // Game loop
        while (!game.isGameOver()) {
            displayBoard(game.getBoard());
            Player currentPlayer = game.getCurrentPlayer();
            System.out.println(currentPlayer.getName() + "'s turn (" + currentPlayer.getSymbol() + ")");

            int[] move = getPlayerMove(game.getBoard().getSize());
            boolean gameOver = game.makeMove(move[0], move[1]);

            if (gameOver) {
                displayBoard(game.getBoard());
                Player winner = game.getWinner();
                if (winner != null) {
                    System.out.println(winner.getName() + " wins!");
                } else {
                    System.out.println("It's a draw!");
                }
                break;
            }
        }

        System.out.println("Game over. Thanks for playing!");
    }

    private int getBoardSize() {
        while (true) {
            System.out.println("Choose board size:");
            System.out.println("1. 3x3 (Classic)");
            System.out.println("2. 5x5");
            System.out.println("3. 7x7");
            System.out.print("Enter your choice (1-3): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1: return 3;
                    case 2: return 5;
                    case 3: return 7;
                    default: System.out.println("Please enter 1, 2, or 3");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }
        }
    }

    private void displayBoard(Board board) {
        int size = board.getSize();
        char[][] grid = board.getGrid();

        // Print column numbers
        System.out.print("   ");
        for (int j = 0; j < size; j++) {
            System.out.print(j + " ");
        }
        System.out.println();

        // Print rows with row numbers
        for (int i = 0; i < size; i++) {
            System.out.print(i + " |");
            for (int j = 0; j < size; j++) {
                System.out.print(grid[i][j] + "|");
            }
            System.out.println();
        }
        System.out.println();
    }

    private int[] getPlayerMove(int boardSize) {
        while (true) {
            System.out.print("Enter your move (row column, e.g., 1 2): ");
            try {
                String[] input = scanner.nextLine().split(" ");
                if (input.length != 2) {
                    throw new IllegalArgumentException();
                }

                int row = Integer.parseInt(input[0]);
                int col = Integer.parseInt(input[1]);

                if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
                    System.out.println("Please enter numbers between 0 and " + (boardSize - 1));
                    continue;
                }

                return new int[]{row, col};
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter two numbers separated by space.");
            }
        }
    }
}
