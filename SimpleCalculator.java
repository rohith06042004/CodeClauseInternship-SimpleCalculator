// Source code is decompiled from a .class file using FernFlower decompiler.
import java.util.InputMismatchException;
import java.util.Scanner;

public class SimpleCalculator {
   public SimpleCalculator() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      boolean var2 = true;
      System.out.println("Welcome to the Simple Console Calculator! ");
      System.out.println("Enter 'exit' to quit at any time.");
      System.out.println("Supported operations: +, -, *, /");

      while(var2) {
         double var3 = 0.0;
         double var5 = 0.0;
         String var7 = "";
         System.out.print("\nEnter first number: ");
         if (var1.hasNext("exit")) {
            var2 = false;
            break;
         }

         try {
            var3 = var1.nextDouble();
         } catch (InputMismatchException var14) {
            System.out.println(" Invalid input. Please enter a valid number.");
            var1.next();
            continue;
         }

         System.out.print("Enter operator (+, -, *, /): ");
         var7 = var1.next();
         if (var7.equalsIgnoreCase("exit")) {
            var2 = false;
            break;
         }

         if (!var7.equals("+") && !var7.equals("-") && !var7.equals("*") && !var7.equals("/")) {
            System.out.println(" Invalid operator. Please use +, -, *, or /.");
         } else {
            System.out.print("Enter second number: ");
            if (var1.hasNext("exit")) {
               var2 = false;
               break;
            }

            try {
               var5 = var1.nextDouble();
            } catch (InputMismatchException var13) {
               System.out.println(" Invalid input. Please enter a valid number.");
               var1.next();
               continue;
            }

            double var8 = 0.0;
            boolean var10 = false;
            switch (var7) {
               case "+":
                  var8 = var3 + var5;
                  break;
               case "-":
                  var8 = var3 - var5;
                  break;
               case "*":
                  var8 = var3 * var5;
                  break;
               case "/":
                  if (var5 == 0.0) {
                     System.out.println("Error: Division by zero is not allowed.");
                     var10 = true;
                  } else {
                     var8 = var3 / var5;
                  }
                  break;
               default:
                  System.out.println("❗ An unexpected error occurred with the operator.");
                  var10 = true;
            }

            if (!var10) {
               System.out.printf("Result: %.2f %s %.2f = %.2f%n", var3, var7, var5, var8);
            }
         }
      }

      var1.close();
      System.out.println("Thank you for using the Simple Console Calculator! ");
   }
}
