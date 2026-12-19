
    import java.util.ArrayList;
import java.util.Scanner;

    public class StudentGradeTracker {

        static Scanner sc = new Scanner(System.in);

        static ArrayList<Student> students = new ArrayList<>();

        // Add student
        static void addStudent() {

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            for (Student s : students) {
                if (s.id == id) {
                    System.out.println("ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter number of subjects: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Invalid number of subjects!");
                return;
            }

            ArrayList<Integer> marks = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                System.out.print("Enter marks for subject " + (i + 1) + ": ");
                int mark = sc.nextInt();

                if (mark < 0 || mark > 100) {
                    System.out.println("Invalid marks! Enter 0-100.");
                    i--;
                    continue;
                }

                marks.add(mark);
            }

            students.add(new Student(id, name, marks));

            System.out.println("Student added successfully!");
        }

        // Display all students
        static void displayStudents() {

            if (students.isEmpty()) {
                System.out.println("No student records found!");
                return;
            }

            for (Student s : students) {
                s.display();
            }
        }

        // Display class summary
        static void classSummary() {

            if (students.isEmpty()) {
                System.out.println("No student records found!");
                return;
            }

            Student topper = students.get(0);
            Student lowest = students.get(0);

            for (Student s : students) {

                if (s.calculateAverage() > topper.calculateAverage()) {
                    topper = s;
                }

                if (s.calculateAverage() < lowest.calculateAverage()) {
                    lowest = s;
                }
            }

            System.out.println("\nClass Summary");
            System.out.println("Total Students: " + students.size());

            System.out.println("Topper: " + topper.name);
            System.out.println("Lowest Average: " + lowest.name);
        }

        // Main method
        public static void main(String[] args) {

            int choice;

            do {
                System.out.println("\n===== STUDENT GRADE TRACKER =====");
                System.out.println("1. Add Student");
                System.out.println("2. Display Students");
                System.out.println("3. Class Summary");
                System.out.println("4. Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        displayStudents();
                        break;

                    case 3:
                        classSummary();
                        break;

                    case 4:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 4);

            sc.close();
        }
    }
