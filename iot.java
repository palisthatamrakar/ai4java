import java.util.Scanner;

/**
 * Write a description of class iot here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class iot
{
      public static void main(String[]args)
      {
          Scanner sc=new Scanner (System.in);
        System.out.println("Enter the water level ");
        int waterLevel=sc.nextInt();
        
        String message=(waterLevel>=1000)?"WARNING:Water level is above 1000":"normal";
         System.out.println("the status is "+message);
      }
}