import org.junit.Before;
import org.junit.Test;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeTest {
    List<Employe> employees;

    @Before
    public void setUp() {
        employees = Employe.employeeData();
    }

    @Test
    public void minSalary() {
        Employe minSalaryEmp = employees.stream().min(Comparator.comparingDouble(e -> e.salary)).orElse(null);
        System.out.println(minSalaryEmp);
    }

    @Test
    public void maxSalary() {
        Employe max = employees.stream().max(Comparator.comparingDouble(e -> e.salary)).orElse(null);
        System.out.println(max);
    }

    @Test
    public void separateOddAndEvenEmpId() {
        System.out.println("Employee with even id");
        employees.stream().filter(e -> e.empId % 2 == 0)
                .forEach(System.out::println);
        System.out.println("Employee with odd id");
        employees.stream().filter(e -> e.empId % 2 != 0)
                .forEach(System.out::println);

    }

    @Test
    public void dept_wise_count() {
        employees.stream().collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.counting()
        )).forEach((k, v) -> System.out.println(k + "  " + v));
    }

    @Test
    public void company_wise_count() {
        employees.stream().collect(Collectors.groupingBy(
                e -> e.company,
                Collectors.counting()
        )).forEach((k, v) -> System.out.println("company :  " + k + " no of emp : " + v));
    }

    @Test
    public void highest_paying_company() {
        String company = employees.stream().max(Comparator.comparingDouble(e -> e.salary))
                .get().company;
        System.out.println(company);
    }

    @Test
    public void avg_salary_in_company() {
        employees.stream().collect(Collectors.groupingBy(
                        e -> e.company,
                        Collectors.averagingDouble(Employe::getSalary)
                )).entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach((entity) -> System.out.println("company : " + entity.getKey() + "  Avg salary : " + entity.getValue()));
    }

    @Test
    public void dept_with_max_salary() {
        employees.stream().collect(Collectors.groupingBy(
                        employe -> employe.dept,
                        Collectors.maxBy(Comparator.comparingDouble(i -> i.salary))
                )).entrySet().stream().max(Comparator.comparingDouble(i -> i.getValue().get().salary))
                .ifPresent(System.out::println);

    }

    @Test
    public void Salary_sum_dept_wise() {
        employees.stream().collect(Collectors.groupingBy(
                Employe::getDept,
                Collectors.summingDouble(Employe::getSalary)
        )).forEach((k, v) -> System.out.println(k + " " + v));
    }

    @Test
    public void avg_salary_dept_wise() {
        employees.stream().collect(Collectors.groupingBy(
                        Employe::getDept,
                        Collectors.averagingDouble(Employe::getSalary)
                )).entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))

                .forEach(entry -> System.out.println(entry.getKey() + "  " + entry.getValue()));
    }

    @Test
    public void max_salary_location_wise() {
        employees.stream().collect(Collectors.groupingBy(
                Employe::getLocation,
                Collectors.maxBy(Comparator.comparingDouble(Employe::getSalary))
        )).forEach((k, v) -> System.out.println(k + " " + v));
    }

    @Test
    public void group_emp_by_location() {
        employees.stream().collect(Collectors.groupingBy(
                Employe::getLocation

        )).forEach((k, v) -> System.out.println(k + " " + v));
    }
}
