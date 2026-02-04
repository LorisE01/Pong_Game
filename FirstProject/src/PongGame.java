import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.Random;

public class PongGame extends JPanel implements MouseMotionListener {

    static final int WINDOW_WIDTH = 640, WINDOW_HEIGHT = 480;
    private Ball gameBall;
    private Paddle userPaddle, comPaddle;
    private int userScore, comScore;
    private int userMouseY;
    private int bounceCount;
    private int totalBounces;


    public void paintComponent(Graphics g){

        //setting up the background with color and size
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);

        //draw components
        gameBall.paint(g);
        userPaddle.paint(g);
        comPaddle.paint(g);

        //draw scoreboard and bounces in total
        g.setColor(Color.WHITE);
        g.drawString("SCORE", 300, 40);
        g.drawString("USER  " + userScore + " | " + comScore + "  COM", 270, 60);

        g.drawString("- " + totalBounces + " -", 312, 430);
        g.drawString("BOUNCES", 293, 450);
    }

    public PongGame() {
        gameBall = new Ball(300, spawnRandomYPosition(100, 380), 3, 3, 10, 3, Color.decode("0xcce92d"));
        userPaddle = new Paddle(30, 200, 75, 5, Color.BLUE);
        comPaddle = new Paddle(600, 200, 75, 5, Color.RED);
        userMouseY = 0;
        bounceCount = 0;
        totalBounces = 0;

        userScore = 0; comScore = 0;

        //listen for motion events on this object (Paddle)
        addMouseMotionListener(this);

    }

    public void gameLogic() {
        //moving the ball every frame
        gameBall.moveBall();
        gameBall.bounceOffEdges(0, WINDOW_HEIGHT);
        userPaddle.movePaddleTowards(userMouseY);
        comPaddle.movePaddleTowards(gameBall.getY());

        userPaddle.checkCollision(gameBall);
        comPaddle.checkCollision(gameBall);

        //check if someone lost
        if (gameBall.getX() < 0) {
            //user has lost
            comScore++;
            reset();
        } else if (gameBall.getX() > WINDOW_WIDTH) {
            //computer has lost
            userScore++;
            reset();
        }

        //check if ball collides with either paddle
        if (userPaddle.checkCollision(gameBall) || comPaddle.checkCollision(gameBall)) {
            gameBall.reverseX();
            bounceCount++;
            totalBounces++;
        }

        //after 5 bounces
        if (bounceCount == 3) {
            bounceCount = 0;
            gameBall.increaseSpeed();
        }
    }

    /*
    resets the game to start a new round
     */
    public void reset() {
        //pause for a second (1000ms)
        try {
            Thread.sleep(1000);
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        gameBall.setX(300);
        gameBall.setY(spawnRandomYPosition(100, 380));
        gameBall.setCX(3);
        gameBall.setCY(3);
        gameBall.setSpeed(3);
        bounceCount = 0;
        totalBounces = 0;
    }

    public static int spawnRandomYPosition(int min, int max) {
        Random r = new Random();
        double randomPosition = r.nextDouble();
        int result = (int) (randomPosition * (max - min)) + min;
        System.out.println("Spawning gameball on position y(" + result + ")");
        return result;
    }


        @Override
        public void mouseDragged(MouseEvent e) {

        }

        @Override
        public void mouseMoved(MouseEvent e) {
        userMouseY = e.getY();
        }
    }
