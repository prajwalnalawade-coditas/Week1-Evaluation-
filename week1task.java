abstract class Emp {

    double baseSalary;
    int attendanceDays;
    int rating;

    static final double pf_per = 0.12;

    Emp(double baseSalary, int attendanceDays, int rating) {
        this.baseSalary = baseSalary;
        this.attendanceDays = attendanceDays;
        this.rating = rating;
    }

    // Different for each employee
    abstract double calculateGross();

    // Same for all
    double attendanceDeduction() {
        double daily = baseSalary / 30;
        int absent = 30 - attendanceDays;
        return absent * daily;
    }

    double calculateBonus(double gross) {
        if (rating == 5) return gross * 0.20;
        if (rating == 4) return gross * 0.15;
        if (rating == 3) return gross * 0.10;
        if (rating == 2) return gross * 0.05;
        return 0;
    }

    double calculatePF() {
        return baseSalary * pf_per;
    }

    double calculateTax(double income) {
        if (income <= 50000) return income * 0.05;
        else if (income <= 100000) return income * 0.10;
        else if (income <= 150000) return income * 0.15;
        else return income * 0.20;
    }

    void printSalary() {

        double gross = calculateGross();
        double bonus = calculateBonus(gross);
        double tax = calculateTax(gross + bonus);
        double pf = calculatePF();
        double attendDed = attendanceDeduction();

        double net = gross + bonus - tax - pf - attendDed;

        System.out.println("Gross Salary: " + gross);
        System.out.println("Bonus: " + bonus);
        System.out.println("Tax: " + tax);
        System.out.println("PF: " + pf);
        System.out.println("Attendance Deduction: " + attendDed);
        System.out.println("Net Salary: " + net);
    }
}

// Developer
class Developer extends Emp {

    int overtimeHours;

    Developer(double baseSalary, int attendanceDays, int rating, int overtimeHours) {
        super(baseSalary, attendanceDays, rating);
        this.overtimeHours = overtimeHours;
    }

    double calculateGross() {
        return baseSalary + (overtimeHours * 500);
    }
}

// Manager
class Manager extends Emp {

    int teamSize;

    Manager(double baseSalary, int attendanceDays, int rating, int teamSize) {
        super(baseSalary, attendanceDays, rating);
        this.teamSize = teamSize;
    }

    double calculateGross() {
        return baseSalary + (teamSize * 1000);
    }
}

// Intern
class Intern extends Emp {

    Intern(double baseSalary, int attendanceDays, int rating) {
        super(baseSalary, attendanceDays, rating);
    }

    double calculateGross() {
        double percent = (attendanceDays / 30.0) * 100;

        if (percent < 70)
            return baseSalary - (baseSalary * 0.20);
        else
            return baseSalary;
    }
}

public class week1task {

    public static void main(String[] args) {

        Emp dev = new Developer(60000, 28, 5, 10);
        dev.printSalary();


        Emp manager = new Manager(80000, 30, 4, 5);
        manager.printSalary();


        Emp intern = new Intern(30000, 20, 3);
        intern.printSalary();
    }
}