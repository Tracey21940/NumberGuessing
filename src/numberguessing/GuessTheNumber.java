/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numberguessing;
import java.util.Scanner;

/**
 *
 * @author Tracey Obi
 */
public class GuessTheNumber {
    public static void main(String[] args) {
        // Step 1: Fix the number to guess
        int numberToGuess = 7;
        int userGuess = 0;

        Scanner scanner = new Scanner(System.in);

        while (userGuess != numberToGuess) {
            System.out.print("Guess a number between 1 and 10: ");
            userGuess = scanner.nextInt();

            if (userGuess != numberToGuess) {
                System.out.println("Try again!");
            }
        }

        System.out.println("Congratulations! You guessed it!");
    }
}