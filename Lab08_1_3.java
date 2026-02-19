import java.util.Scanner;

class Student {

    private int id;
    private String firstname;
    private String lastname;
    private int mid;
    private int fin;
    private int hw;


    public Student(int id, String firstname, String lastname,
                   int mid, int fin, int hw) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.mid = mid;
        this.fin = fin;
        this.hw = hw;
    }


    public int getTotal() {
        return mid + fin + hw;
    }

    public char getGrade() {
        int total = getTotal();

        if (total >= 80)
            return 'A';
        else if (total >= 70)
            return 'B';
        else if (total >= 60)
            return 'C';
        else if (total >= 50)
            return 'D';
        else
            return 'F';
    }


    public void display() {
        System.out.println("\n------ Grade Report ------");
        System.out.println("ID : " + id);
        System.out.println("Name : " + firstname + " " + lastname);
        System.out.println("Midterm : " + mid);
        System.out.println("Final : " + fin);
        System.out.println("Homework : " + hw);
        System.out.println("Total : " + getTotal());
        System.out.println("Grade : " + getGrade());
    }
}

public class Lab08_1_3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student id : ");
        int id = sc.nextInt();

        System.out.print("Enter firstname : ");
        String firstname = sc.next();

        System.out.print("Enter lastname : ");
        String lastname = sc.next();

        System.out.print("Enter midterm [30] : ");
        int mid = sc.nextInt();

        System.out.print("Enter final [30] : ");
        int fin = sc.nextInt();

        System.out.print("Enter homework [40] : ");
        int hw = sc.nextInt();

        Student s1 = new Student(id, firstname, lastname, mid, fin, hw);


        s1.display();

        sc.close();
    }
}
