package MathOperations;
import java.util.Scanner;


/**
 * Write a description of class conversion here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class conversion
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter seconds ");
        int sec=sc.nextInt();
        int hours=sec/3600;
        int remaining=sec%3600;
        int minutes=remaining/60;        
        int seconds=remaining%60;
        System.out.println("time is "+hours+"hours"+"\n"+minutes+"min"+"\n"+seconds);
        
    }
}