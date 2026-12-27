import java.util.Scanner;
class Student {
    private int roll;
    private String name;
    private int marks;
    void setDetails(int r, String n, int m) {
        roll = r;
        name = n;
        setMarks(m);
    }
    void setMarks(int m) {
        if (m >= 0 && m <= 100)
            marks = m;
    }
    int getMarks() {
        return marks;
    }
    void display() {
        String grade;
        if (marks >= 90)
            grade = "A";
        else if (marks >= 75)
            grade = "B";
        else if (marks >= 60)
            grade = "C";
        else
            grade = "Fail";
        System.out.println("Roll Number: " + roll);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}
class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int roll = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int marks = sc.nextInt();
        Student s = new Student();
        s.setDetails(roll, name, marks);
        s.display();
    }
}
