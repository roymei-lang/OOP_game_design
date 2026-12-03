package FinalProj;

import javax.sound.sampled.*;

public class Ghost {
    //properties 
    private int x;
    private int y; 
    private int startX;
    private int startY;
    private int randChaseDistance;

    private Player player; 

    private Clip eatClip;
    private boolean justAte = false;

    //constructor 
    public Ghost(Player player){
        this.player = player; 
        this.x = player.getCol();
        this.y = player.getRow();
        this.startX = x;
        this.startY = y; 

        randomizeChaseDistance();
        loadEatSound();

    }

    //setting up the sound 
    private void loadEatSound(){
        try{
            AudioInputStream audioInput = AudioSystem.getAudioInputStream( Ghost.class.getResource("/FinalProj/dramatic-synth-echo-43970.wav"));
            eatClip = AudioSystem.getClip();
            eatClip.open(audioInput);   
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    //play the sound 
    private void playEatSound(){
        if (eatClip == null) return;

        if (eatClip.isRunning()) {
            eatClip.stop();
        }
        eatClip.setFramePosition(0);
        eatClip.start();
    }

    //generates the chase range => 0-1 steps 
    private void randomizeChaseDistance(){
        randChaseDistance = (int) ((Math.random() * 2));
    }

    //calculates the distance to the player by the pythogras theorem
    private double distanceToPlayer(){
        int dx = player.getCol() - x;
        int dy = player.getRow() - y; 
        return Math.sqrt(dx * dx + dy * dy);
    }

    //the ghost chases the player
    public void chase() {
        if(player.getCount() < 3){
            return;
        }

        randomizeChaseDistance();

        for(int i = 0; i < randChaseDistance; i++){
            if(hasEatenPlayer()){
                eatPlayer();
                return;
            }

            moveTowardPlayer(); //moves one tile at a time
        }

        if(hasEatenPlayer()){
            eatPlayer();
        }
    }

    //move towards the players coordinates one tile  
    private void moveTowardPlayer(){
        int px = player.getCol();
        int py = player.getRow();

        int dx = px - x; 
        int dy = py - y; 

        //moves along the axis where the distance is greater
        if(Math.abs(dx)>= Math.abs(dy)){
            //moves horizontally 
            if(dx > 0){
                x++;
            }
            else if (dx < 0){
                x--;
            } 
        }
        else{
            //moves vertically
            if(dy > 0){
                y++;
            }
            else if (dy < 0){
                y--;
            } 
        }

    }

    //checks if ghost has eaten player and returns a boolean
    private boolean hasEatenPlayer() {
        return x == player.getCol() && y == player.getRow();
    }

    //after ghost eats player 
    private void eatPlayer(){
        if (justAte) return; 
        justAte = true;

        playEatSound();
        player.loseLife();

        System.out.println("You've been Eaten!! Lives left: " + player.getLife());

        player.setPosition();
        resetToStart();

        justAte = false;
    }

    //reset to spawn in original position
    private void resetToStart(){
        this.x = startX;
        this.y = startY;
        randomizeChaseDistance();
    }

    //getters 
    public int getX(){
        return x;
    }

    public int getY(){
        return y; 
    }

    public double getDistanceToPlayer(){
        return distanceToPlayer();
    }

}