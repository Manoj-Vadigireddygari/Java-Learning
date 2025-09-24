package StreamsCoding;

import java.util.ArrayList;
import java.util.List;

public class Employee {

    private String name;
    private int age;
    private String department;
    private double salary;
    private String designation;
    private int level;
    public Employee(String name, int age, String department, double salary, String designation, int level) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
        this.designation = designation;
        this.level = level;
    }

    public String name() {
        return name;
    }

    public int age() {
        return age;
    }

    public String department() {
        return department;
    }

    public double salary() {
        return salary;
    }

    public String designation() {
        return designation;
    }

    public int level() {
        return level;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", designation='" + designation + '\'' +
                ", level=" + level +
                '}';
    }

    public static void main(String[] args) {

        List<Employee> listOfEmployees = new ArrayList<>();

        listOfEmployees.add(new Employee("Ram", 30, "Engineering", 5000, "SDE III", 10));
        listOfEmployees.add(new Employee("Shyam", 28, "Engineering", 1000, "SDE II", 8));
        listOfEmployees.add(new Employee("Joe", 25, "Sales", 550.56, "Sales Associate", 5));
        listOfEmployees.add(new Employee("Rohit", 40, "Management", 10000, "Senior Manager", 19));
        listOfEmployees.add(new Employee("James", 40, "Management", 10001, "Senior Manager", 19));

      listOfEmployees.stream().filter(e->e.salary() >= 500.0).forEach(System.out::println);
    }
}
