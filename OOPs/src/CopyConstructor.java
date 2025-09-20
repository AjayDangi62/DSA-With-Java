public class CopyConstructor {
    public static void main(String[] args) {
        // Create first student using default constructor
        Students a1 = new Students();
        a1.name = "Ajay";
        a1.roll = 123;
        a1.password = "abcd";
        a1.marks[0] = 100;
        a1.marks[1] = 90;
        a1.marks[2] = 80;

        // Create second student using copy constructor
        Students a2 = new Students(a1);
        a2.password = "xyz"; // change password (to check independence)
        a1.marks[1] = 50;    // change original marks (to check deep copy)

        // Print both students' data
        a1.printInfo();
        a2.printInfo();
    }
}

class Students {
    String name;
    int roll;
    String password;
    int marks[];

    // Default constructor
    Students() {
        marks = new int[3];
    }

    // Copy constructor (Deep Copy)
    Students(Students s1) {
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        this.password = s1.password;

        // Deep copy for marks[]
        for (int i = 0; i < marks.length; i++) {
            this.marks[i] = s1.marks[i];
        }
    }

    // Method to print student info
    void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Password: " + password);
        System.out.print("Marks: ");
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println("\n----------------------");
    }
}
