package Collections.Comparator;

import java.util.Comparator;


public class EmployeeComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee e1, Employee e2) {

       return Integer.compare(e2.getSalary(), e1.getSalary());

    }
}
