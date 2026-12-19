
    import java.util.ArrayList;

    public class Student {

        int id;
        String name;
        ArrayList<Integer> marks;

        // Constructor
        Student(int id, String name, ArrayList<Integer> marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        // Calculate average
        double calculateAverage() {
            int sum = 0;

            for (int mark : marks) {
                sum += mark;
            }

            return (double) sum / marks.size();
        }

        // Find highest marks
        int findHighest() {
            int highest = marks.get(0);

            for (int mark : marks) {
                if (mark > highest) {
                    highest = mark;
                }
            }

            return highest;
        }

        // Find lowest marks
        int findLowest() {
            int lowest = marks.get(0);

            for (int mark : marks) {
                if (mark < lowest) {
                    lowest = mark;
                }
            }

            return lowest;
        }

        // Display student details
        void display() {
            System.out.println("\nStudent ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
            System.out.println("Average: " + calculateAverage());
            System.out.println("Highest Marks: " + findHighest());
            System.out.println("Lowest Marks: " + findLowest());
        }
    }

