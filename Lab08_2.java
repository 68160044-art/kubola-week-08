import java.util.Scanner;

public class Lab08_2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student3 s1 = new Student3();
        Student3 s2 = new Student3();

        System.out.println("=== Enter Student 1 Information ===");
        s1.inputData(sc);
        s1.calculateTotal();
        s1.calculateGrade();

        System.out.println("\n=== Enter Student 2 Information ===");
        s2.inputData(sc);
        s2.calculateTotal();
        s2.calculateGrade();

        System.out.println("\n=== Student Report ===");
        s1.displayData();
        s2.displayData();

        sc.close();
    }
}

 class Student3 {

    String id;
    String firstName;
    String lastName;
    int mid, fin, hw;
    int total;
    String grade;

    void inputData(java.util.Scanner sc) {
        System.out.print("Student ID: ");
        id = sc.nextLine();

        System.out.print("First Name: ");
        firstName = sc.nextLine();

        System.out.print("Last Name: ");
        lastName = sc.nextLine();

        System.out.print("Midterm Score: ");
        mid = sc.nextInt();

        System.out.print("Final Score: ");
        fin = sc.nextInt();

        System.out.print("Homework Score: ");
        hw = sc.nextInt();
        sc.nextLine();
    }

    void calculateTotal() {
        total = mid + fin + hw;
    }

    void calculateGrade() {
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

    void displayData() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Total Score: " + total);
        System.out.println("Grade: " + grade);
        System.out.println("---------------------------");
    }
}
