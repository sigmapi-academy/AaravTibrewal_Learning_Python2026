package Chapter1;
import javax.swing.*;


/**
 * Write a description of class MyWindow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MyWindow
{
    public static void main(String args[]){
        JFrame f = new JFrame();
        f.setSize(600, 400);
        f.setVisible(true);
        f.setTitle("Nothing! Just testing");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}