import java.util.*;
import java.io.*;

class Student {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {

        if (marks >= 90)
            return "A";
        else if (marks >= 80)
            return "B";
        else if (marks >= 70)
            return "C";
        else if (marks >= 60)
            return "D";
        else
            return "F";
    }

    @Override
    public String toString() {
        return id + "\t" + name + "\t" + marks + "\t" + getGrade();
    }
}

public class StudentGradeTracker {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Calculate Average");
            System.out.println("5. Highest Marks");
            System.out.println("6. Lowest Marks");
            System.out.println("7. Save Data to File");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    calculateAverage();
                    break;

                case 5:
                    highestMarks();
                    break;

                case 6:
                    lowestMarks();
                    break;

                case 7:
                    saveToFile();
                    break;

                case 8:
                    System.out.println("Program Exited.");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 8);
    }

    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(id, name, marks));

        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {

        if(students.isEmpty()) {
            System.out.println("No Records Found.");
            return;
        }

        System.out.println("\nID\tName\tMarks\tGrade");

        for(Student s : students) {
            System.out.println(s);
        }
    }

    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for(Student s : students) {

            if(s.getId() == id) {
                System.out.println("\nStudent Found");
                System.out.println("ID: " + s.getId());
                System.out.println("Name: " + s.getName());
                System.out.println("Marks: " + s.getMarks());
                System.out.println("Grade: " + s.getGrade());
                found = true;
                break;
            }
        }

        if(!found) {
            System.out.println("Student Not Found.");
        }
    }

    static void calculateAverage() {

        if(students.isEmpty()) {
            System.out.println("No Records Available.");
            return;
        }

        double sum = 0;

        for(Student s : students) {
            sum += s.getMarks();
        }

        double avg = sum / students.size();

        System.out.printf("Average Marks: %.2f\n", avg);
    }

    static void highestMarks() {

        if(students.isEmpty()) {
            System.out.println("No Records Available.");
            return;
        }

        Student top = students.get(0);

        for(Student s : students) {

            if(s.getMarks() > top.getMarks()) {
                top = s;
            }
        }

        System.out.println("Highest Scorer");
        System.out.println("Name: " + top.getName());
        System.out.println("Marks: " + top.getMarks());
    }

    static void lowestMarks() {

        if(students.isEmpty()) {
            System.out.println("No Records Available.");
            return;
        }

        Student low = students.get(0);

        for(Student s : students) {

            if(s.getMarks() < low.getMarks()) {
                low = s;
            }
        }

        System.out.println("Lowest Scorer");
        System.out.println("Name: " + low.getName());
        System.out.println("Marks: " + low.getMarks());
    }

    static void saveToFile() {

        try {

            FileWriter fw = new FileWriter("StudentData.txt");

            for(Student s : students) {
                fw.write(s.toString() + "\n");
            }

            fw.close();

            System.out.println("Data Saved Successfully.");

        } catch(Exception e) {

            System.out.println("Error Saving File.");
        }
    }
}