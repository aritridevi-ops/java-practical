class Employee {
    double salary;

    Employee(double salary) {
        this.salary = salary;
    }

    double calculateSalary() {
        return salary;
    }
}

class Manager extends Employee {
    Manager(double salary) {
        super(salary);
    }

    double calculateSalary() {
        return salary + 5000;
    }
}

class Developer extends Employee {
    Developer(double salary) {
        super(salary);
    }

    double calculateSalary() {
        return salary + 3000;
    }
}

public class MainE {
    public static void main(String[] args) {

        Manager m = new Manager(30000);
        Developer d = new Developer(25000);

        System.out.println("Manager Salary: " + m.calculateSalary());
        System.out.println("Developer Salary: " + d.calculateSalary());
    }
}