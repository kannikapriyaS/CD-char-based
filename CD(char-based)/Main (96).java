//Write a Java Program to check whether a character is uppercase, lowercase, digit, or special symbol.
import java.util.Scanner;
public class Main{
    public static void main (String[] args) {
         Scanner sc=new Scanner ( System.in );
          char ch = sc.next().charAt(0);

        if (ch >='A' && ch<='Z')
            System.out.println("uppercase");
        else if( ch>='a' && ch <='z')
            System.out.println("lowercase");
            else 
            System.out.println("digit");
         
    }
}