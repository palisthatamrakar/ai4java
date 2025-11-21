import java.util.Scanner;

/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the firstNumber");
        int firstValue=sc.nextInt();
        System.out.println("Enter the secondNumber");
        int secondValue=sc.nextInt();
        
        int sum=firstValue+secondValue;
        System.out.println("the sum is "+sum);
        
        int minus=firstValue-secondValue;
        System.out.println("the answer is "+minus);
        
        int multiply=firstValue*secondValue;
        System.out.println("the answer is "+multiply);
        
        int divide=firstValue%secondValue;
        System.out.println("the answer is "+divide);
        
        
    }
}