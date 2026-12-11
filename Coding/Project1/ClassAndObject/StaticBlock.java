package ClassAndObject;


/**
 * Write a description of class StaticBlock here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StaticBlock
{
    {
        System.out.print("\n");
        int i, j;
        for(i = 1; i <= 5; i++){
            for(j = i; j <= 5; j++){
                System.out.print(j + " ");
            }
            System.out.print("\n");
        }
    }
}