import java.util.Scanner; // this line is important!

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // don't miss this
        System.out.print("Enter your birth year: ");
        int birthYear = sc.nextInt();

        int currentYear = java.time.Year.now().getValue();
        int age = currentYear - birthYear;

        System.out.println("Your age is: " + age + " years.");
    }
}

