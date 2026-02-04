import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    static JFrame pongFrame = new JFrame("Pong");
    static ImageIcon icon = new ImageIcon("Resources/PongLogo.png");

    public static void main(String[] args) {
        //program exits on close button and stops running
        pongFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        //size of the game will be 480x640, the size of the JFrame needs to be slightly larger
        pongFrame.setSize(650,515);

        //sets the Icon Image in the top left corner of the frame
        pongFrame.setIconImage(icon.getImage());

        PongGame game = new PongGame();

        //adds the game to the frame
        pongFrame.add(game);

        //show the window - visibility is true
        pongFrame.setVisible(true);


        Timer timer = new Timer(33, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game.gameLogic();

                //repaint the screen
                game.repaint();
            }
        });

        timer.start();
    }
}