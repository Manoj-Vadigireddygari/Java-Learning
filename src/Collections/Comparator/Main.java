package Collections.Comparator;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Employee e1 = new Employee("Manoj",30000);
        Employee e2 = new Employee("Rahul",40000);
        Employee e3 = new Employee("Rajesh",50000);
        Employee e4 = new Employee("sekhar",70000);
        Employee e5 = new Employee("Prathap",80000);

        List<Employee> employees = new ArrayList<>();

        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);
        employees.add(e5);

        Predicate<Employee>  greatherThan40 = (e)-> e.getSalary() > 40000;
        Predicate<Employee>  lessThan40 = (e)-> e.getSalary() < 70000;
        Predicate<Employee>  Combine = greatherThan40.and(lessThan40);
        Map<Employee,Integer> sortedList =   employees.stream().filter(Combine).collect(Collectors.toMap(e -> e, Employee:: getSalary));

        Map<Employee,Integer> sorted = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toMap(e->e, Employee::getSalary,(old, w)->w,LinkedHashMap::new));


        System.out.println(sorted);

//      System.out.println(sortedList);
    }
}