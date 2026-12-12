package ClassAndObject;
import java.util.*;

/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    int rollNum;
    String name, email;

    Student(){
        System.out.print("\nConstructor called");
    }

    /**
     * Student() parametrized Constructor 
     * @param rn int Enter roll number
     * @param nm String Enter name of Student
     * @param em String Enter the email of Student
     */
    Student(int rn, String nm, String em){
        rollNum = rn;
        name = nm;
        email = em;
    }

    /**
     * Copy constructor, here we pass Object of the class as parameter
     */
    Student(Student st){
        rollNum = st.rollNum;
        name = st.name;
        email = st.email;
    }
    
    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter roll Number: ");
        rollNum = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter email: ");
        email = sc.next();
    }

    public void display(){
        System.out.print("\n====Student Information====");
        System.out.print("\nRoll number: " + rollNum+
            "\nName: " + name + "\nEmail: " + email+
            "\n===========================\n");
    }

    public static void main(String[] args){
        System.out.print("\f");
        Student st = new Student();
        st.input();
        st.display();
        //System.out.print("\nargs[0]: " +args[0]+
        //   "\nargs[1]: " + args[1]+"\n");
        Student st1 = new Student();
        Student st2 = new Student(2, "Vijay", "vijay@gmail.com");
        st2.display();
        // System.err.print("Hello!");
        Student copy = new Student(st2);
        copy.display();
        st2.input();
        st2.display();
    }
}