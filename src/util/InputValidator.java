package util;

import java.util.Scanner;

public class InputValidator {

    public static int readInt(Scanner sc, String message) {

        while (true) {

            try {

                System.out.print(message);
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                MessageUtil.error("Please Enter a Valid Integer.");
            }
        }
    }

    public static double readDouble(Scanner sc, String message) {

        while (true) {

            try {

                System.out.print(message);
                return Double.parseDouble(sc.nextLine());

            } catch (NumberFormatException e) {

                MessageUtil.error("Please Enter a Valid Salary.");
            }
        }
    }

    public static String readName(Scanner sc, String message) {

        while (true) {

            System.out.print(message);
            String name = sc.nextLine();

            if (name.matches("[A-Za-z ]+")) {
                return name;
            }

            MessageUtil.error("Name should contain only alphabets.");
        }
    }

}