import java.util.Scanner;

public class Main {

    // Number of students
    public static int getNumberOfStudents(Scanner s) {

        int students;

        while (true) {
            System.out.print("Enter number of students: ");

            if (s.hasNextInt()) {
                students = s.nextInt();

                if (students > 0) {
                    return students;
                }
            } else {
                s.next();
            }

            System.out.println("Error: Number of students must be greater than zero.");
        }
    }

    // transport cost
    public static double getTransportCost(Scanner s) {

        double transportCost;

        while (true) {
            System.out.print("Enter transport cost per student: ");

            if (s.hasNextDouble()) {
                transportCost = s.nextDouble();

                if (transportCost >= 0) {
                    return transportCost;
                }
            } else {
                s.next();
            }

            System.out.println("Error: Transport cost cannot be negative.");
        }
    }

    // Lunch boolean
    public static boolean getLunchChoice(Scanner s) {

        while (true) {
            System.out.print("Will the group have lunch? (yes/no): ");

            String answer = s.next();

            if (answer.equalsIgnoreCase("yes")) {
                return true;
            } else if (answer.equalsIgnoreCase("no")) {
                return false;
            }

            System.out.println("Error: Please enter yes or no.");
        }
    }

    // Cost for one student
    public static double calculateCost(double transportCost, boolean lunch) {

        double total = 12;

        total = total + transportCost;

        if (lunch == true) {
            total = total + 7;
        }

        return total;
    }

    // Total cost for the group
    public static double calculateGroupCost(int students, double costPerStudent) {

        double groupCost = students * costPerStudent;

        return groupCost;
    }

    // Final summary
    public static void displaySummary(int students, double transportCost,
                                      boolean lunch, double costPerStudent,
                                      double groupCost) {

        System.out.println("===== SCHOOL TRIP COST SUMMARY =====");

        System.out.println("Number of students: " + students);
        System.out.println("Transport per student: €" + transportCost);
        System.out.println("Admission per student: €12.0");

        if (lunch == true) {
            System.out.println("Lunch per student: €7.0");
        } else {
            System.out.println("Lunch: Not selected");
        }

        System.out.println("Cost per student: €" + costPerStudent);
        System.out.println("Total group cost: €" + groupCost);

        System.out.println("====================================");
    }

    // Main method
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int students = getNumberOfStudents(s);

        double transportCost = getTransportCost(s);

        boolean lunch = getLunchChoice(s);

        double costPerStudent = calculateCost(transportCost, lunch);

        double groupCost = calculateGroupCost(students, costPerStudent);

        displaySummary(students, transportCost, lunch,
                costPerStudent, groupCost);


    }
}