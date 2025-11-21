import java.util.Scanner;

/**
 * Write a description of class student4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class student4
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter student name");
        String studentName= sc.nextLine();
        System.out.println("Enter age");
        int studentAge= sc.nextInt();
        System.out.println("Enter GPA");
        float stduentGpa= sc.nextFloat();
    }
}