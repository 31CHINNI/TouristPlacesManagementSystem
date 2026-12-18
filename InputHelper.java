
package tourism.util;

import java.util.Scanner;

public class InputHelper {

    private static Scanner sc = new Scanner(System.in);

    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            }

            System.out.println("Please enter a valid integer.");
            sc.nextLine();
        }
    }

    public static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextDouble()) {
                double value = sc.nextDouble();
                sc.nextLine();
                return value;
            }

            System.out.println("Please enter a valid number.");
            sc.nextLine();
        }
    }

    public static String readString(String message) {

        System.out.print(message);
        return sc.nextLine().trim();
    }
}

