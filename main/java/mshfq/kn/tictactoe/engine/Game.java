package mshfq.kn.tictactoe.engine;

public class Game {
    private final Board board;
    private final Player[] players;
    private int currentPlayerIndex;

    public Game(int boardSize, Player player1, Player player2) {
        this.board = new Board(boardSize);
        this.players = new Player[]{player1, player2};
        this.currentPlayerIndex = 0;
    }

    public boolean makeMove(int row, int col) {
        Player currentPlayer = getCurrentPlayer();
        if (board.makeMove(row, col, currentPlayer.getSymbol())) {
            if (board.checkWin(currentPlayer.getSymbol())) {
                return true; // Game won
            }
            if (board.isFull()) {
                return true; // Game drawn
            }
            switchPlayer();
            return false; // Game continues
        }
        return false; // Invalid move
    }

    public Player getCurrentPlayer() {
        return players[currentPlayerIndex];
    }

    private void switchPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % 2;
    }

    public Board getBoard() {
        return board;
    }

    public boolean isGameOver() {
        Player currentPlayer = getCurrentPlayer();
        return board.checkWin(currentPlayer.getSymbol()) || board.isFull();
    }

    public Player getWinner() {
        if (board.checkWin(players[0].getSymbol())) {
            return players[0];
        } else if (board.checkWin(players[1].getSymbol())) {
            return players[1];
        }
        return null; // Draw
    }
}
