package FinalProj;

public class Player {
    // properties
    private int row; // Row of player in map
    private int col; // Column of player in map
    private int count;  // Number of moves made by player
    private int life = 3; // Player's life count. Deducted by 1 when player is caught by Snake

    // constructor
    public Player() { // Creates object Player, initial row = 1, col = 1, count = 0, life = 3
        row = 1;
        col = 1;
        count = 0;
    }
    // methods
    public void moveUp() { // called when input is 'w' & the return of isWall('w') is false in GamePlay
        if (row > 1) {
            row--;
            count++;
        } else {
            System.out.println("You can't move up any further!");
        }
    }
    public void moveDown(int maxRows) { // called when input is 's' & the return of isWall('s') is false in GamePlay. Parameter should be map.length - 1
        if (row < maxRows) {
            row++;
            count++;
        } else {
            System.out.println("You can't move down any further!");
        }
    }
    public void moveLeft() { // called when input is 'a' & the return of isWall('a') is false in GamePlay
        if (col > 1) {
            col--;
            count++;
        } else {
            System.out.println("You can't move left any further!");
        }
    }
    public void moveRight(int maxCols) { // called when input is 'd' & the return of isWall('d') is false in GamePlay. Parameter should be map[0].length - 1
        if (col < maxCols) {
            col++;
            count++;
        } else {
            System.out.println("You can't move right any further!");
        }
    }
    public void setPosition() { // Resets player position to (1,1) when caught by Snake
        row = 1;
        col = 1;
    }
    // getters and setters
    public int loseLife() { // Deducts Player's life by 1 when caught by Snake
        count = 0;
        return life--;
    }
    // getters
    public int getRow() { // returns current row of player
        return row;
    }
    public int getCol() { // returns current column of player
        return col;
    }
    public int getCount() { // returns number of moves made by player
        return count;
    }
    public int getLife() { // returns current life of player
        return life;
    }
}