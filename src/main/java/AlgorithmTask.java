import java.util.Scanner;

public class AlgorithmTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter a name: ");
        String name = scanner.nextLine();

        System.out.print("Enter array elements separated by space: ");
        String[] input = scanner.nextLine().split(" ");

        if (number > 7) {
            System.out.println("Hello");
        }

        if (name.equals("John")) {
            System.out.println("Hello, John");
        } else {
            System.out.println("There is no such name");
        }

        System.out.println("Multiples of 3:");
        for (int i = 0; i < input.length; i++) {
            int val = Integer.parseInt(input[i]);
            if (val % 3 == 0) {
                System.out.println(val);
            }
        }

        scanner.close();
    }
}
