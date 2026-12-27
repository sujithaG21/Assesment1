import java.util.*;
class Patient {
    private int id, age;
    private String name;
    Patient(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }
    int getId() {
        return id;
    }
    void setAge(int a) {
        age = a;
    }
    void display() {
        System.out.println(id + " " + name + " " + age);
    }
}
class PatientManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> patients = new ArrayList<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();
            patients.add(new Patient(id, name, age));
        }
        int search = sc.nextInt();
        int update = sc.nextInt();
        int newAge = sc.nextInt();
        int delete = sc.nextInt();
        Patient found = null;
        for (Patient p : patients) {
            if (p.getId() == search) {
                found = p;
                break;
            }
        }
        if (found != null) {
            System.out.print("Patient Found: ");
            found.display();
        } else {
            System.out.println("Patient Not Found: " + search);
        }
        for (Patient p : patients) {
            if (p.getId() == update) {
                p.setAge(newAge);
                System.out.println("Patient Age Updated Successfully");
            }
        }
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId() == delete) {
                patients.remove(i);
                System.out.println("Patient Removed Successfully");
                break;
            }
        }
        System.out.println("Final Patient List:");
        for (Patient p : patients)
            p.display();
    }
}
