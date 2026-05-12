/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package game.UI;

import game.process.Board;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.management.timer.Timer;
import javax.swing.JButton;

/**
 *
 * @author serapeon
 */
public class CellListener implements ActionListener {
    
    private Board easyBoard;
    private Board mediumBoard;
    // need these variables to store the previous button that was clicked since evt
    // is only the current button
    private JButton button1;
    private JButton button2;
    // flags to check whether both buttons have been clicked
    private boolean button1HasName;
    private boolean button2HasName;
    
   
    public CellListener(Board m) {
        // this should be like this according to the instructions
        easyBoard = m;
        mediumBoard = m;
        button1HasName = false;
        button2HasName = false;
    }
    
    /**
     * sets the current button as button1 and "saves" it so that it can be
     * compared with the next button
     * @param nr1 
     */
    public void setButton1(JButton nr1) {
        button1 = nr1;
        button1HasName = true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // if small board
        if (easyBoard.getSize() == 4) {
            // if the first button has been clicked then the current button is the second 
            // button
            if (button1HasName) {
                button2 = (JButton)e.getSource();
                // change background color on button2
                changeColor(button2, easyBoard.getColor(Integer.parseInt(button2.getName())-1));
                button2HasName = true;
            }

            // if first button then it is saved as first button and 
            // background color changed
            if (!button1HasName) {
                setButton1((JButton)e.getSource());
                changeColor(button1, easyBoard.getColor(Integer.parseInt(button1.getName())-1));
            }

            // if both buttons have been clicked then they can be compared
            if (button1HasName && button2HasName) {

                // check whether the background colors are the same and the names too
                // to prevent getting a pair by clicking twice on the same button
                // (it's still possible but I don't know how to fix that)
                if ( easyBoard.getColor(Integer.parseInt(button1.getName())-1).equals(easyBoard.getColor(Integer.parseInt(button2.getName())-1)) )  {
                    easyBoard.increaseOpen();
                    button1HasName = false;
                    button2HasName = false;
                    if (easyBoard.allOpen()) {
                        easyBoard.newGame();
                        // this is done to get a popup dialog window with 
                        // the message that the game is finished. This line is 
                        // taken from teacher slides
                        ((GameUI)button1.getTopLevelAncestor()).gameFinished();

                    }

                }
                else {
                    easyBoard.lowerScore();
                    // to write to the score window. Taken from teacher slides
                    ((GameUI)button1.getTopLevelAncestor()).writeMessage(String.valueOf(easyBoard.getPoints()));
                    waitOneSec();
                    // gray background color set back on
                    changeColor(button1, null);
                    changeColor(button2, null);
                    button1HasName = false;
                    button2HasName = false;
                }
            }
        }
        // same for medium board
        if (easyBoard.getSize() == 20) {
            if (button1HasName) {
                button2 = (JButton)e.getSource();
                changeColor(button2, mediumBoard.getColor(Integer.parseInt(button2.getName())-1));
                button2HasName = true;
            }

            if (!button1HasName) {
                setButton1((JButton)e.getSource());
                changeColor(button1, mediumBoard.getColor(Integer.parseInt(button1.getName())-1));
            }

            if (button1HasName && button2HasName) {

                if ( mediumBoard.getColor(Integer.parseInt(button1.getName())-1).equals(mediumBoard.getColor(Integer.parseInt(button2.getName())-1)) )  {
                    mediumBoard.increaseOpen();
                    button1HasName = false;
                    button2HasName = false;
                    if (mediumBoard.allOpen()) {
                        mediumBoard.newGame();
                        ((GameUI)button1.getTopLevelAncestor()).gameFinished();

                    }

                }
                else {
                    mediumBoard.lowerScore();
                    ((GameUI)button1.getTopLevelAncestor()).writeMessage(String.valueOf(mediumBoard.getPoints()));
                    waitOneSec();
                    changeColor(button1, null);
                    changeColor(button2, null);
                    button1HasName = false;
                    button2HasName = false;
                }
            }
        }
    }
    
    /**      
     * Changes the color of a button. Given method   
     *      
     * @param button      
     * @param c      
     */     
    private void changeColor (JButton button, Color c) {         
        button.setBackground(c);         
        button.paint(button.getGraphics());     
    } 
    
    /**      
     * Wait for one second. Given method    
     */     
    private void waitOneSec() {         
        try {             
            Thread.sleep(Timer.ONE_SECOND);
        } catch (InterruptedException ex) { 
            Logger.getLogger(CellListener.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
