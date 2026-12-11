package ClassAndObject;


/**
 * Write a description of class T here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class T
{
    int x;
}
class M
{
    int y;
}
class N{
    int z;
}

public class Main{
    public static void main(String[] args){
        T obt = new T();
        M obm = new M();
        N obn = new N();
        
        obt.x = 100;
        obm.y = 200;
        obn.z = 300;
        
        System.out.print("\nobt.x = " + obt.x);
        System.out.print("\nobm.y = " + obm.y);
        System.out.print("\nobn.z = " + obn.z);
    }
}