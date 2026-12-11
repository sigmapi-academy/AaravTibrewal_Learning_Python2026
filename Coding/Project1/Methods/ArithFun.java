package Methods;

/**
 * Write a description of class ArithmeticFunctions here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArithFun
{
    public float add(float x, float y){
        return x + y;
    }

    public float sub(float x, float y){
        return x - y;
    }

    public float mul(float x, float y){
        return x * y;
    }

    public float div(float x, float y){
        return x / y;
    }

    //remainder only works with integers
    public int mod(int x, int y){
        return x % y;
    }
    
    public float exp(float x, float y){
        if(y == 0){
            return 1;
        }
        float p = 1;
        for(;y > 0; y--){
            p = p * x;
        }
        return p;
    }
}

