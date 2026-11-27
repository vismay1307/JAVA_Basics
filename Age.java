import java.util.Scanner;

public class Age {
   int currentYear=2026;
   int birthYear;
   public static void main(String[] args) {
   System.out.print("Enter your birth year: ");
   Scanner scanner = new Scanner(System.in);
   int birthYear = scanner.nextInt();
   int age = 2026 - birthYear;
   System.out.println("Your age in 2026 will be: " + age);
   scanner.close();
   }

}
