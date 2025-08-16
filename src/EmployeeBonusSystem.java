// Q11: Employee Bonus System

// Custom Exception for invalid salary
class InvalidBonusSalaryException extends Exception {
    public InvalidBonusSalaryException(String message) {
        super(message);
    }
}

// Base Class
abstract class BonusEmployee {
    private String name;
    private double salary;

    // Constructor with validation
    public BonusEmployee(String name, double salary) throws InvalidBonusSalaryException {
        if (salary <= 0) {
            throw new InvalidBonusSalaryException("Salary must be greater than 0 for employee: " + name);
        }
        this.name = name;
        this.salary = salary;
    }

    // Encapsulation (Getters)
    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // Abstract method for bonus (Polymorphism)
    public abstract double calculateBonus();
}

// Subclass: Permanent Employee
class BonusPermanentEmployee extends BonusEmployee {
    public BonusPermanentEmployee(String name, double salary) throws InvalidBonusSalaryException {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20; // 20% bonus
    }
}

// Subclass: Contract Employee
class BonusContractEmployee extends BonusEmployee {
    public BonusContractEmployee(String name, double salary) throws InvalidBonusSalaryException {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10; // 10% bonus
    }
}

// Main Class
public class EmployeeBonusSystem {
    public static void main(String[] args) {
        try {
            BonusEmployee emp1 = new BonusPermanentEmployee("messi", 5000);
            BonusEmployee emp2 = new BonusContractEmployee("joe root", 4000);
            BonusEmployee emp3 = new BonusPermanentEmployee("travis head", 6000);

            System.out.println(emp1.getName() + " Bonus: " + emp1.calculateBonus());
            System.out.println(emp2.getName() + " Bonus: " + emp2.calculateBonus());
            System.out.println(emp3.getName() + " Bonus: " + emp3.calculateBonus());

        } catch (InvalidBonusSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
