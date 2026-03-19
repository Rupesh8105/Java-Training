class Employee {
    double calculateSalary() {
        return 0;
    }
}

class FullTimeEmployee extends Employee {
    double calculateSalary() {
        return 50000;
    }
}

class PartTimeEmployee extends Employee {
    double calculateSalary() {
        return 20000;
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee e;
        e = new FullTimeEmployee();
        System.out.println("Salary: " + e.calculateSalary());
    }
}
