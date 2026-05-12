package game.process;

import java.awt.Color;

/**
 * Interface for the business logic class in the memory game. Manages the size of the board,
 * the points, the colors on the board, and the number of correctly opened cells
 *
 * In the implementation of BoardInterface (Board) it might be good to have a color palette with 10 colors 
 * and a random object 
 * 
 * The following method definitions are all public. You must program them in the Board class
 * You should also program private methods in the Board class. 
 * 
 */
public interface BordInterface {

    
    /**
     * Returns true if all cells are correctly opened and the game is finished
     *
     * @return
     */
    boolean allOpen();

    
    /**
     * Returns color number i from the colors array
     *
     * @param i
     * @return color (Color)
     */
    Color getColor(Integer i);
    
    int getSize();

    /**
     * Increases the counter (open) by one that keeps track of how many cells are
     * correctly open, i.e. colors are the same.
     */
    void increaseOpen();
    
    /**
     * Lowers score by one
     *
     * @return score
     */
    int lowerScore();

    /**
     * Starts a new game. Resets the points and sets random colors in the colors array
     * which contains elements of type Color
     */
    void newGame();
    
}