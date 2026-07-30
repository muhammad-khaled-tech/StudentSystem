package utils;

import database.Data;

import java.util.Scanner;

public class InputValidators {

    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer number.");
            }
        }
    }

    public static String readName(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Error: Name cannot be empty.");
                continue;
            }
            if (input.matches("[a-zA-Z][a-zA-Z\\s]+[a-zA-Z]")) { // to allow spaces between names
                return input;
            }
            System.out.println("Error: Name must contain letters only (No numbers/symbols).");
        }
    }

    public static boolean isValidGrade(double grade) {
        return grade >= 0 && grade <= 100;
    }

    public static int getUniqueId(Scanner scanner, String prompt) {
        while (true) {
            int id = readInt(scanner, prompt);
            if (Data.isStudentIdTaken(id)) {
                System.out.println("Error: ID " + id + " is already taken! Try another one.");
            } else {
                return id;
            }
        }
    }
}
