import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
   public NumberGuessingGame() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      Random var2 = new Random();
      int var3 = 0;
      boolean var4 = true;
      System.out.println(" Welcome to the Number Guessing Game!");

      while(var4) {
         byte var5 = 1;
         byte var6 = 100;
         byte var7 = 5;
         int var8 = var2.nextInt(var6 - var5 + 1) + var5;
         int var9 = var7;
         boolean var10 = false;
         System.out.println("\nI have chosen a number between " + var5 + " and " + var6 + ".");
         System.out.println("You have " + var7 + " attempts to guess it!");

         while(var9 > 0) {
            System.out.print("Enter your guess: ");
            int var11 = var1.nextInt();
            --var9;
            if (var11 == var8) {
               System.out.println(" Correct! You guessed the number in " + (var7 - var9) + " attempts!");
               var10 = true;
               ++var3;
               break;
            }

            if (var11 > var8) {
               System.out.println(" Too high! Attempts left: " + var9);
            } else {
               System.out.println(" Too low! Attempts left: " + var9);
            }
         }

         if (!var10) {
            System.out.println(" You ran out of attempts! The correct number was: " + var8);
         }

         System.out.print("\nDo you want to play again? (yes/no): ");
         String var12 = var1.next().trim().toLowerCase();
         var4 = var12.equals("yes");
      }

      System.out.println(" Game Over! You won " + var3 + " rounds.");
      var1.close();
   }
}
