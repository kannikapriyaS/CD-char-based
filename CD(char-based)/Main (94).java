//Write a Java Program to check whether the ASCII value of a character is even or odd.
import java.util.Scanner;
public class Main{
    public static void main (String[] args) {
         Scanner sc=new Scanner ( System.in );
         char ch = sc.next().charAt(0);
         int ascii = ch;
         
         if(ascii%2==0){
             System.out.println("even");
         }
         
         else{
             System.out.println("odd");
         }
         
    }
}