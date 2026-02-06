package conditionalStatement;

import java.util.Scanner;

public class NumberIsEvenOrPositive {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        if(num >= 0 && num % 2 == 0) {
            System.out.println("Number is Positive and Even");
        } else if(num >= 0 && num % 2 != 0) {
            System.out.println("Number is Positive and Odd");
        } else if(num < 0 && num % 2 == 0) {
            System.out.println("Number is Negative and Even");
        } else {
            System.out.println("Number is Negative and Odd");
        }
        
    }
}
