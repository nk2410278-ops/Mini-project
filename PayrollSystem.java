class Employee {
    String name;
    int id;
    double basicSalary;
    double hra;
    double da;
    double grossSalary;

    Employee(String name, int id, double basicSalary) {
        this.name = name;
        this.id = id;
        this.basicSalary = basicSalary;

        hra = basicSalary * 0.20; 
        da = basicSalary * 0.10;  

        grossSalary = basicSalary + hra + da;
    }

    void display() {
        System.out.println("----- Payroll Details -----");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Gross Salary: " + grossSalary);
    }
}

public class PayrollSystem {
    public static void main(String[] args) {

        Employee emp1 = new Employee("Naveen", 101, 20000);

        emp1.display();
    }
}