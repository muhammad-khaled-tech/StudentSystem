package MyUtils;
import database.Data;
import entity.Student;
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

  public static String readString(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();
      if (!input.isEmpty()) {
        return input;
      }
      System.out.println(" Error: Input cannot be empty.");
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
      if (input.matches("[a-zA-Z][a-zA-Z\\s]+[a-zA-Z]")) {      //-------------------> to ignore spaces
        return input;
      } else {
        System.out.println(
            "Error: Name must contain letters only (No numbers/symbols).");
      }
    }
  }

  public static double readGrade(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine();
      try {
        double grade = Double.parseDouble(input.trim());
        if (grade >= 0 && grade <= 100) {
          return grade;
        }
        System.out.println("Error: Grade must be between 0 and 100.");
      } catch (NumberFormatException e) {
        System.out.println("Error: Please enter a valid decimal number.");
      }
    }
  }

  public static int getUniqueId(Scanner scanner, String prompt) {
    while (true) {
      int id = InputValidators.readInt(scanner, prompt);
      boolean isExist = false;
      for (Student student : Data.allStudents) {
        if (student.getStudentId().equals(id)) {
          isExist = true;
          break;
        }
      }

      if (isExist) {
        System.out.println("Error: ID " + id +
                           " is already taken! Try another one.");
      } else {
        return id;
      }
    }
  }
}
