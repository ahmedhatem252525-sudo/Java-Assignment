package JavaAssignment;

import java.util.Scanner;

public class Assignment
{
    public static void main(String[] args) {

        PrintNumber();
        PrintNumberEvenoOROdd();
        CheckNumberType();
        int result = calculateSum();
        System.out.println("Sum = " + result);


    }



    /**
     * Prints numbers in descending order, starting from 10
     * and ending at 1.
     */
public static void PrintNumber(){

        for( int i = 1; i <= 10; i++ ){
            System.out.println(i);
        }


}
    /**
     * Displays numbers from 1 to 10 and identifies
     * whether each number is even or odd.
     */
    public static void PrintNumberEvenoOROdd(){
        for( int i = 1; i <= 10; i++ ){
            if( i % 2 == 0 ){
                System.out.println(i + " is even");


            }else {
                System.out.println(i + " is odd");
            }
        }

    }
/**
 * Checks whether a given number is positive,
 * negative, or zero.
 *
 * @return Positive, Negative, or Zero
 */

public static void CheckNumberType(){

    System.out.println("please enter a number");
    Scanner sc = new Scanner(System.in);
    int number = sc.nextInt();

    if( number > 0 ){
        System.out.println( number + " is Positive");

    } else if (number < 0) {
        System.out.println( number + " is Negative");

    }else {
        System.out.println( number + " is Zero");
    }


}
    /**
     * Adds two integer values together.
     *
     * @return the sum of the two integers
     */
public static int calculateSum() {

    Scanner input = new Scanner(System.in);

    System.out.print("Enter first number: ");
    int number1 = input.nextInt();

    System.out.print("Enter second number: ");
    int number2 = input.nextInt();

    return number1 + number2;


}
}




