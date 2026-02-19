import java.util.Scanner;

class Student2 {

    private int id;
    private String firstname;
    private String lastname;
    private int mid;
    private int fin;
    private int hw;
    private int total;
    private char grade;

    Scanner sc = new Scanner(System.in);

    public void readData() {
        System.out.print("Enter student id : ");
        id = sc.nextInt();

        System.out.print("Enter firstname : ");
        firstname = sc.next();

        System.out.print("Enter lastname : ");
        lastname = sc.next();

        System.out.print("Enter midterm [30] : ");
        mid = sc.nextInt();

        System.out.print("Enter final [30] : ");
        fin = sc.nextInt();

        System.out.print("Enter homework [40] : ");
        hw = sc.nextInt();
    }

    public void findTotal() {
        total = mid + fin + hw;
    }

    public void computeGrade() {
        if (total >= 80)
            grade = 'A';
        else if (total >= 70)
            grade = 'B';
        else if (total >= 60)
            grade = 'C';
        else if (total >= 50)
            grade = 'D';
        else
            grade = 'F';
    }

    public void showReport() {
        System.out.println("\n------ Grade Report ------");
        System.out.println("ID : " + id);
        System.out.println("Name : " + firstname + " " + lastname);
        System.out.println("Midterm : " + mid);
        System.out.println("Final : " + fin);
        System.out.println("Homework : " + hw);
        System.out.println("Total : " + total);
        System.out.println("Grade : " + grade);
    }
}

public class Lab08_1_3_2 {

    public static void main(String[] args) {

        Student2 s1;

        s1 = new Student2();

        s1.readData();
        s1.findTotal();
        s1.computeGrade();
        s1.showReport();
    }
}
