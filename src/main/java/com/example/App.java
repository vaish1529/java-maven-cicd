
package com.example;

public class App {

    public double calculateTotalSalary(double basicSalary, double bonus) {
        return basicSalary + bonus;
    }

    public static void main(String[] args) {

        App employee = new App();

        double basicSalary = 30000;
        double bonus = 5000;

        double totalSalary =
                employee.calculateTotalSalary(basicSalary, bonus);

        System.out.println("===== Employee Details =====");
        System.out.println("Employee ID: 101");
        System.out.println("Employee Name: Rahul");
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + totalSalary);
    }
}
