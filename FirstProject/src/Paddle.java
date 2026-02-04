import java.awt.*;

public class Paddle {

    private int x, y, height, speed;
    private Color color;

    static final int PADDLE_WIDTH = 15;

    public Paddle(int x, int y, int height, int speed, Color color) {
        this.x = x;
        this.y = y;
        this.height = height;
        this.speed = speed;
        this.color = color;
    }

    public void paint(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, PADDLE_WIDTH, height);
    }

    public void movePaddleTowards(int moveToY) {
        //location of the center of the paddle
        int centerY = y + height / 2;

        if (Math.abs(centerY - moveToY) > speed) {

            if (centerY > moveToY) {
                y -= speed;
            }
            if (centerY < moveToY) {
                y += speed;
            }
        }
    }

    public boolean checkCollision(Ball b) {
        int rightX = x + PADDLE_WIDTH;
        int bottomY = y + height;

        //check if the Ball is between the x values
        if (b.getX() > (x - b.getSize()) && b.getX() < rightX) {
            //check if the Ball is between the y values
            if(b.getY() > y && b.getY() < bottomY) {
                b.reverseX();
                return true;
            }
        }
        //if we get here, one of the checks failed, and the ball has not collided
        return false;
        }
    }

