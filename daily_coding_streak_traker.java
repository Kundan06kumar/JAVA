
import java.time.LocalDate;
import java.util.Scanner;

public class CodingStreak {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int streak = 0;

        System.out.println("================================");
        System.out.println("      JAVA CODING STREAK");
        System.out.println("================================");

        System.out.print("Enter your coding days: ");
        int days = sc.nextInt();

        for (int i = 1; i <= days; i++) {
            streak++;

            System.out.println("Day " + i +
                    " | Status: Completed ");
        }

        System.out.println("\n🔥 Current Streak: " + streak + " Days");

        if (streak >= 30) {
            System.out.println("🏆 Achievement: Coding Legend!");
        } else if (streak >= 7) {
            System.out.println("🚀 Achievement: Consistency King!");
        } else {
            System.out.println("💻 Keep Coding. Never Give Up!");
        }

        System.out.println("================================");
        System.out.println("      CODE EVERY SINGLE DAY");
        System.out.println("================================");

        sc.close();
    }
}
