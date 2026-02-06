package filehandling;

import java.io.Console;

public class ConsoleReadTest {

    public static void main(String[] args) {

        Console c = System.console();

        String name = c.readLine("Enter your name : ");

        System.out.println("Thank you " + name);
    }
}
