import java.io.*;
import java.util.*;

// ---------- Part (b) Student class for Serialization ----------
class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    int studentID;
    String name;
    String grade;

    public Student(int studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    public void display() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
    }
}

// ---------- Part (c) Employee class ----------
class Employee {
    int id;
    String name;
    String designation;
    double salary;

    public Employee(int id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + designation + "," + salary;
    }

    public static Employee fromString(String line) {
        String[] parts = line.split(",");
        return new Employee(
            Integer.parseInt(parts[0]),
            parts[1],
            parts[2],
            Double.parseDouble(parts[3])
        );
    }
}

// ---------- Main Program (All Parts) ----------
public class MainProgram {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;
        do {
            System.out.println("\n====== MAIN MENU ======");
            System.out.println("1. Sum of Integers (Autoboxing & Unboxing)");
            System.out.println("2. Serialize & Deserialize Student");
            System.out.println("3. Employee Management System (File Handling)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    sumOfIntegers();
                    break;
                case 2:
                    serializeDeserializeStudent();
                    break;
                case 3:
                    employeeManagementMenu();
                    break;
                case 4:
                    System.out.println("Exiting program... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }

    // ---------- Part (a): Autoboxing & Unboxing ----------
    public static void sumOfIntegers() {
        System.out.println("\n--- Sum of Integers using Autoboxing & Unboxing ---");
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter integers separated by spaces: ");
        String input = sc.nextLine();
        String[] tokens = input.split(" ");

        for (String s : tokens) {
            Integer num = Integer.parseInt(s); // String → int → Integer (Autoboxing)
            numbers.add(num);
        }

        int sum = 0;
        for (Integer n : numbers) {
            sum += n; // Unboxing (Integer → int)
        }

        System.out.println("Sum of all integers: " + sum);
    }

    // ---------- Part (b): Serialization & Deserialization ----------
    public static void serializeDeserializeStudent() {
        System.out.println("\n--- Serialization & Deserialization ---");

        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Grade: ");
            String grade = sc.nextLine();

            Student s1 = new Student(id, name, grade);

            // Serialize
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.dat"));
            oos.writeObject(s1);
            oos.close();
            System.out.println("Student object serialized successfully!");

            // Deserialize
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.dat"));
            Student s2 = (Student) ois.readObject();
            ois.close();

            System.out.println("\nDeserialized Student details:");
            s2.display();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------- Part (c): Employee Management Menu ----------
    public static void employeeManagementMenu() {
        int choice;
        do {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    displayEmployees();
                    break;
                case 3:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        } while (choice != 3);
    }

    // ---------- Add Employee ----------
    public static void addEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Designation: ");
            String desig = sc.nextLine();
            System.out.print("Enter Salary: ");
            double sal = Double.parseDouble(sc.nextLine());

            Employee emp = new Employee(id, name, desig, sal);

            BufferedWriter bw = new BufferedWriter(new FileWriter("employees.txt", true));
            bw.write(emp.toString());
            bw.newLine();
            bw.close();
            System.out.println("Employee added successfully!");
        } catch (IOException e) {
            System.out.println("Error while writing file: " + e.getMessage());
        }
    }

    // ---------- Display Employees ----------
    public static void displayEmployees() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("employees.txt"));
            String line;
            System.out.println("\n--- Employee Records ---");
            while ((line = br.readLine()) != null) {
                Employee e = Employee.fromString(line);
                System.out.println("ID: " + e.id + ", Name: " + e.name + ", Designation: " + e.designation + ", Salary: " + e.salary);
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("No employee data found. Add employees first!");
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}
