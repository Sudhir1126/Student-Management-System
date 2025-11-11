import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

// Student class must be Serializable to save objects into a file
class Student implements Serializable {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll No: " + rollNo + " | Name: " + name + " | Marks: " + marks);
    }
}

public class StudentRecordManagementV2 {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "students.dat";

    // Load students from file at program start
    @SuppressWarnings("unchecked")
    static void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (ArrayList<Student>) ois.readObject();
            System.out.println("✅ Data loaded successfully!\n");
        } catch (FileNotFoundException e) {
            System.out.println("⚠️ No existing data found. Starting fresh.\n");
        } catch (Exception e) {
            System.out.println("❌ Error loading data: " + e.getMessage());
        }
    }

    // Save students to file after every operation
    static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("❌ Error saving data: " + e.getMessage());
        }
    }

    // Add student
    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(roll, name, marks));
        saveData();
        System.out.println("✅ Student added successfully!\n");
    }

    // View all students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No student records found.\n");
            return;
        }
        System.out.println("---- Student Records ----");
        for (Student s : students) {
            s.display();
        }
        System.out.println();
    }

    // Update student
    static void updateStudent() {
        System.out.print("Enter Roll No to update: ");
        int roll = sc.nextInt();
        boolean found = false;

        for (Student s : students) {
            if (s.rollNo == roll) {
                sc.nextLine();
                System.out.print("Enter new name: ");
                s.name = sc.nextLine();
                System.out.print("Enter new marks: ");
                s.marks = sc.nextDouble();
                saveData();
                System.out.println("✅ Record updated successfully!\n");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("⚠️ Student not found.\n");
        }
    }

    // Delete student
    static void deleteStudent() {
        System.out.print("Enter Roll No to delete: ");
        int roll = sc.nextInt();
        boolean removed = students.removeIf(s -> s.rollNo == roll);

        if (removed) {
            saveData();
            System.out.println("✅ Record deleted successfully!\n");
        } else {
            System.out.println("⚠️ Student not found.\n");
        }
    }

    // Main menu
    public static void main(String[] args) {
        System.out.println("🎓 Welcome to Student Record Management System (v2.0) 🎓");
        loadData(); // Load data from file at start

        int choice;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5:
                    System.out.println("💾 Saving and exiting...");
                    saveData();
                    System.out.println("👋 Goodbye!");
                    break;
                default:
                    System.out.println("⚠️ Invalid choice! Try again.\n");
            }
        } while (choice != 5);
    }
}
