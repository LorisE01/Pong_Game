import java.awt.*;

public class Ball {

    private int x, y, cx, cy, size, speed;
    private Color color;
    static final int MAX_SPEED = 7;

    //ball constructor assigns values to instance variables
    public Ball(int x, int y, int cx, int cy, int size, int speed, Color color) {
        this.x = x;
        this.y = y;
        this.cx = cx;
        this.cy = cy;
        this.size = size;
        this.speed = speed;
        this.color = color;
    }

    //method to draw the ball
    public void paint(Graphics g) {

        //set the brush color to the ball color
        g.setColor(color);

        //paint the ball at x, y with a width and height of the ball (size variable)
        g.fillOval(x, y, size, size);
    }

    public void moveBall() {
        x += cx;
        y += cy;
    }

    public void bounceOffEdges(int top, int bottom) {

        //if ball goes over the screen edge, bounce it off and reverse its movement
        if (y > bottom - size) {
            reverseY();
        } else if (y < top) {
            reverseY();
        }
    }

    public void increaseSpeed() {
        //make sure current speed is less than max speed before incrementing
        if (speed < MAX_SPEED) {
            speed++;

            //update cy and cx with the new speed
            cx = (cx / Math.abs(cx) * speed);
            cy = (cy / Math.abs(cy) * speed);
        }
    }

    public void reverseX() {
        cx *= -1;
    }

    public void reverseY() {
        cy *= -1;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getSize() {
        return size;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setCX(int cx) {
        this.cx = cx;
    }

    public void setCY(int cy) {
        this.cy = cy;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
