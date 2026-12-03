package FinalProj;

import java.util.Scanner;

public class GamePlay {

    private Map map;
    private Player player;
    private Ghost ghost;
    private Scanner input;
    private boolean gameOver;

    //constructor
    public GamePlay() {
        map = new Map();
        player = new Player();
        ghost = new Ghost(player);
        input = new Scanner(System.in);
        gameOver = false;
    }

    //main game loop
    public void start() {
        System.out.println("---- Maze Runner ----");
        System.out.println("Use W A S D to move. Reach the exit (E). Avoid the snake.\n");

        while (!gameOver) {
            printBoard();
            movePlayer();
            updateGhost();
            checkWinOrLoss();
        }

        input.close();
    }

    //player movement
    private void movePlayer() {
        System.out.print("Move (W A S D): ");
        char move = input.next().toLowerCase().charAt(0);

        int r = player.getRow();
        int c = player.getCol();

        if (move == 'w') {
            if (!map.isWall(r - 1, c)) { //basically saying "is the tile above the player a wall?". Use same logic for following code
                player.moveUp();
            }
        }
        else if (move == 's') {
            if (!map.isWall(r + 1, c)) {
                player.moveDown(map.getRows() - 2);
            }
        }
        else if (move == 'a') {
            if (!map.isWall(r, c - 1)) {
                player.moveLeft();
            }
        }
        else if (move == 'd') {
            if (!map.isWall(r, c + 1)) {
                player.moveRight(map.getCols() - 2);
            }
        }
        else {
            System.out.println("Invalid input!");
        }
    }

    //ghost movement
    private void updateGhost() {
        ghost.chase();
    }

    //check win/loss 
    private void checkWinOrLoss() {
        // win 
        if (map.isExit(player.getRow(), player.getCol())) {
            printBoard();
            System.out.println("YOU ESCAPED! YOU WIN!");
            gameOver = true;
            return;
        }

        //loss 
        if (player.getLife() <= 0) {
            printBoard();
            System.out.println("GAME OVER!");
            gameOver = true;
        }
    }

    //prints the board each turn
    private void printBoard() {
        for (int r = 0; r < map.getRows(); r++) {
            for (int c = 0; c < map.getCols(); c++) {

                if (r == player.getRow() && c == player.getCol()) {
                    System.out.print("😃");
                }
                else if (r == ghost.getY() && c == ghost.getX()) {
                    System.out.print("👹");
                }
                else {
                    System.out.print(map.getTile(r, c)+ " ");
                }
            }
            System.out.println();
        }

        System.out.println(
            "Lives: " + player.getLife() +
            " | Moves: " + player.getCount() +
            " | Ghost Distance: " +
            String.format("%.2f", ghost.getDistanceToPlayer())
        );
        System.out.println();
    }
}