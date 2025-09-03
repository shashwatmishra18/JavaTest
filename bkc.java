package OOPs;

import java.util.Scanner;
import java.util.Random;

public class bkc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1; // 1 to 100
        int guess;
        int attempts = 0;

        System.out.println("=== Number Guessing Game ===");
        System.out.println("1 se 100 ke beech ka ek number socha hai, guess karo!");

        do {
            System.out.print("Apna guess daalo: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < numberToGuess) {
                System.out.println("Bada number try karo!");
            } else if (guess > numberToGuess) {
                System.out.println("Chhota number try karo!");
            } else {
                System.out.println("Wah! Sahi pakde ho 🎉");
                System.out.println("Aapne " + attempts + " attempts me guess kiya.");
            }
        } while (guess != numberToGuess);

        sc.close();
    }
}


