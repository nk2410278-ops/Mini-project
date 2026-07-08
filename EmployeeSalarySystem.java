class Employee {
    String name;
    int id;
    double basicSalary;
    double bonus;
    double totalSalary;

    Employee(String name, int id, double basicSalary, double bonus) {
        this.name = name;
        this.id = id;
        this.basicSalary = basicSalary;
        this.bonus = bonus;
        this.totalSalary = basicSalary + bonus; 
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + totalSalary);
    }
}

public class EmployeeSalarySystem {
    public static void main(String[] args) {

        Employee emp1 = new Employee("Naveen", 101, 25000, 5000);

        emp1.display();
    }
}