import java.util.Scanner;
class Employee {
    int id;
    String name;
    double basicSalary, bonus;
    void acceptDetails(int i, String n, double b, double bo) {
        id = i;
        name = n;
        basicSalary = b;
        bonus = bo;
    }
    double calculateSalary() {
        return basicSalary + bonus;
    }
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + (int)basicSalary);
        System.out.println("Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)calculateSalary());
    }
}
class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double basic = sc.nextDouble();
        double bonus = sc.nextDouble();
        Employee e = new Employee();
        e.acceptDetails(id, name, basic, bonus);
        e.display();
    }
}
