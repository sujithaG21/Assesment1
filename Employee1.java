import java.util.Scanner;
class Employee1{
    int id;
    String name;
    double salary;
    Employee1(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }
    double calculateSalary() {
        return salary;
    }
    String getRole() {
        return "Employee";
    }
}
class Developer extends Employee {
    Developer(int i, String n, double s) {
        super(i, n, s);
    }
    double calculateSalary() {
        return salary * 1.20;
    }
    String getRole() {
        return "Developer";
    }
}
class Manager extends Employee {
    Manager(int i, String n, double s) {
        super(i, n, s);
    }
    double calculateSalary() {
        return salary * 1.40;
    }
    String getRole() {
        return "Manager";
    }
}
class RoleSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine();
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double salary = sc.nextDouble();
        Employee e;
        if (type.equalsIgnoreCase("Developer"))
            e = new Developer(id, name, salary);
        else
            e = new Manager(id, name, salary);
        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + e.getRole());
        System.out.println("Total Salary: " + e.calculateSalary());
    }
}
