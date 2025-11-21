package MathOperations;
import java.util.Scanner;


/**
 * Write a description of class grade here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class grade
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your grades");
        float grade=sc.nextFloat();
        
        String grades=(grade>=40)?"pass":"fail";
          System.out.println("Your grade is "+grades);
        
        
        
    }
}