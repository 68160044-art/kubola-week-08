import java.util.Scanner;

public class Lab08_3_2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student6[] students = new Student6[10];

        for (int i = 0; i < students.length; i++) {

            System.out.println("\n=== Enter Student " + (i + 1) + " Information ===");

            System.out.print("Student ID: ");
            String id = sc.nextLine();

            System.out.print("First Name: ");
            String firstName = sc.nextLine();

            System.out.print("Last Name: ");
            String lastName = sc.nextLine();

            System.out.print("Midterm Score: ");
            int mid = sc.nextInt();

            System.out.print("Final Score: ");
            int fin = sc.nextInt();

            System.out.print("Homework Score: ");
            int hw = sc.nextInt();
            sc.nextLine();

            students[i] = new Student6(id, firstName, lastName, mid, fin, hw);
        }

        System.out.println("\n=== Student Report ===");

        for (Student6 s : students) {
            s.displayData();
        }

        sc.close();
    }
}
class Student6 {

    private String id;
    private String firstName;
    private String lastName;
    private int mid;
    private int fin;
    private int hw;
    private int total;
    private String grade;


    public Student6(String id, String firstName, String lastName,
                   int mid, int fin, int hw) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.mid = mid;
        this.fin = fin;
        this.hw = hw;
        calculateTotal();
        calculateGrade();
    }

    private void calculateTotal() {
        total = mid + fin + hw;
    }

    private void calculateGrade() {
        if (total >= 80)
            grade = "A";
        else if (total >= 70)
            grade = "B";
        else if (total >= 60)
            grade = "C";
        else if (total >= 50)
            grade = "D";
        else
            grade = "F";
    }

    public void displayData() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Total Score: " + total);
        System.out.println("Grade: " + grade);
        System.out.println("---------------------------");
    }
}
