import java.util.Scanner;

public class PersonalGreeting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter your full name: ");
        String name = scanner.nextLine();

        System.out.print("Please enter your age: ");
        int age = scanner.nextInt();

        System.out.println();
        System.out.println("Welcome, " + name + "!");
        System.out.println("You are " + age + " years young. Have a great day!");

        scanner.close();
    }
}
