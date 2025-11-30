import java.util.Scanner;

public class SchoolProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        School school = new School();
        int userChoice;

        do {
            displayMenu();
            userChoice = scanner.nextInt();

            switch (userChoice) {
                case 1:
                    addStudent(school, scanner);
                    break;
                case 2:
                    updateStudentMoyenne(school, scanner);
                    break;
                case 3:
                    removeStudent(school, scanner);
                    break;
                case 4:
                    school.listAdmittedStudents();
                    break;
                case 5:
                    System.out.println("Enter the section:");
                    scanner.nextLine();
                    String section = scanner.nextLine();
                    school.listStudentsInSection(section);
                    break;
                case 0:
                    System.out.println("\nGoodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (userChoice != 0);

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n\tMENU");
        System.out.println("\t  1. Add Student");
        System.out.println("\t  2. Update Student Moyenne");
        System.out.println("\t  3. Remove Student");
        System.out.println("\t  4. List Admitted Students");
        System.out.println("\t  5. List Students in a Section");
        System.out.println("\t  0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addStudent(School school, Scanner scanner) {
        System.out.print("Enter the student's name: ");
        String name = scanner.next();
        System.out.print("Enter the student's section: ");
        String section = scanner.next();
        System.out.print("Enter the student's moyenne: ");
        float moyenne = scanner.nextFloat();

        try {
            Student student = new Student(name, section, moyenne);
            school.addStudent(student);
        } catch (MoyenneException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateStudentMoyenne(School school, Scanner scanner) {
        System.out.print("Enter the student number: ");
        int studentNumber = scanner.nextInt();
        System.out.print("Enter the new moyenne: ");
        float newMoyenne = scanner.nextFloat();

        school.updateStudentMoyenne(studentNumber, newMoyenne);
    }

    private static void removeStudent(School school, Scanner scanner) {
        System.out.print("Enter the student number: ");
        int studentNumber = scanner.nextInt();

        school.removeStudent(studentNumber);
    }
}

class School {
   
}

class Student {
   
}

class MoyenneException extends Exception {
   
}