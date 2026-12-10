
package org.tnsif.cg.c2tc.oops;

class Employee1 {

    private String name;
    private int employeeid;
    private double salary;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmployeeid(int employeeid) {
        this.employeeid = employeeid;
    }

    public int getEmployeeid() {
        return employeeid;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}

public class UsingEncapsulation {

    public static void main(String[] args) {

        Employee1 emp = new Employee1();

        emp.setName("sagar");
        emp.setEmployeeid(830860);
        emp.setSalary(100000);

        System.out.println("Employee ID: " + emp.getEmployeeid());
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Salary: " + emp.getSalary());
    }
}
