package nguyenthanhnhanGiT2;

public class person {
	 // Attributes
    protected String name;
    protected int age;
    protected String address;

    // Constructor
    public Person(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    // Display information
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
    }
}

// Employee inherits Person
class Employee extends Person {

    // Employee attributes
    private double salary;
    private double rate;

    // Constructor
    public Employee(String name, int age, String address,
                    double salary, double rate) {
        super(name, age, address);
        this.salary = salary;
        this.rate = rate;
    }

    // Salary calculation
    public double calculateSalary() {
        return salary * rate;
    }

    // Display employee information
    
    public void display() {
        super.display();
        System.out.println("Salary: " + salary);
        System.out.println("Rate: " + rate);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

