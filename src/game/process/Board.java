/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package game.process;

import java.awt.Color;

/**
 *
 * @author serapeon
 */
public class Board implements BordInterface {
    
    private int points;
    private final int size;
    private Color[] colors;
    private int open;
    
    // n is the size of the board
    public Board(int n) {
        size = n;
        colors = new Color[n];
        newGame();
    }

    /**
     * checks if all windows have been opened in the game
     * @return boolean true if all are open
     */
    @Override
    public boolean allOpen() {
        return open == (size/2);
    }
    
    /**
     * Returns color number i from the colors array
     *
     * @param i
     * @return color (Color)
     */
    @Override
    public Color getColor(Integer i) {
        return colors[i];
    }
    
    @Override
    public int getSize() {
        return size;
    }
    
    /**
     * Increases the counter (open) by one that keeps track of how many cells are
     * correctly open, i.e. colors are the same.
     */
    @Override
    public void increaseOpen() {
        open++;
    }
    
    /**
     * Lowers score by one
     *
     * @return score
     */
    @Override
    public int lowerScore() {
        return points--;
    }

    /**
     * Starts a new game. Resets the points and sets random colors in the colors array
     * which contains elements of type Color
     */
    @Override
    public void newGame() {
        points = 0;
        
        if (colors.length == 4) {
            colors[0] = Color.RED;
            colors[1] = Color.GREEN; 
            colors[2] = Color.RED;
            colors[3] = Color.GREEN; 
        }
        if (colors.length == 20) {
            colors[0] = Color.RED;
            colors[1] = Color.GREEN; 
            colors[2] = Color.BLUE;
            colors[3] = Color.YELLOW;
            colors[4] = Color.BLACK;
            colors[5] = Color.WHITE;
            colors[6] = Color.PINK;
            colors[7] = Color.CYAN;
            colors[8] = Color.MAGENTA;
            colors[9] = Color.ORANGE;
            colors[10] = Color.RED;
            colors[11] = Color.GREEN; 
            colors[12] = Color.BLUE;
            colors[13] = Color.YELLOW;
            colors[14] = Color.BLACK;
            colors[15] = Color.WHITE;
            colors[16] = Color.PINK;
            colors[17] = Color.CYAN;
            colors[18] = Color.MAGENTA;
            colors[19] = Color.ORANGE;
        }
    }
    
    public int getPoints() {
        return points;
    }
}
