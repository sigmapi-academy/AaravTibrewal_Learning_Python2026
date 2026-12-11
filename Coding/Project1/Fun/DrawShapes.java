package Fun;
import javax.swing.*;
import java.awt.*;


/**
 * Write a description of class DrawShapes here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DrawShapes extends JFrame
{
    private static final Color[] CIRCLE_COLORS = {Color.RED, Color.BLUE,
    Color.GREEN, Color.MAGENTA};
    private int numOfCircles;
    public void input(){
        numOfCircles = Integer.parseInt(
        JOptionPane.showInputDialog("Enter number of circles to draw: "));
    }
    @Override
    public void paint(Graphics g){
        super.paint(g);
        int start = 0;
        int radius = Math.min(getWidth(), getHeight())/10;
        int centerX = 50, centerY = 50;
        //Math.random() 
        while(start < numOfCircles){
            g.setColor(CIRCLE_COLORS[start % CIRCLE_COLORS.length]);
            g.fillOval(centerX, centerY, 2*radius, 2*radius);
            g.setColor(Color.BLACK);
            g.drawOval(centerX, centerY, 2*radius, 2*radius);
            start++;
            centerX += 120;
            //centerY += 100;
        }
    }
    
    public static void main(String args[]){
        DrawShapes ds = new DrawShapes();
        ds.input();
        ds.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ds.setVisible(true);
        ds.setSize(800, 600);
        ds.setLocationRelativeTo(null); //centered
    }
}