import org.junit.Before;
import org.junit.Test;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeTest2 {

    List<Employe> employees;

    @Before
    public void setUp() {
        employees = Employe.employeeData();
    }


    @Test
    public void minSalery() {
        Optional<Double> minSalery = employees.stream().map(e -> e.salary).min(Comparator.comparingDouble(e -> e));
        System.out.println(minSalery.get());
    }

    @Test
    public void minSaleryEmp() {
        Employe employee = employees.stream().min(Comparator.comparingDouble(e -> e.salary)).orElse(null);
        System.out.println(employee);
    }

    @Test
    public void maxSaleryEmp() {
        Employe employee = employees.stream().max(Comparator.comparingDouble(e -> e.salary)).orElse(null);
        System.out.println(employee);
    }

    @Test
    public void evenEmpId() {
        employees.stream().filter(employe -> employe.empId % 2 == 0)
                .forEach(System.out::println);
    }

    @Test
    public void empCountDept_wise() {
        employees.stream().collect(

                Collectors.groupingBy(e -> e.dept,
                        Collectors.counting()
                )
        ).forEach((k, v) -> System.out.println(k + " " + v));
    }

    @Test
    public void company_wise_count() {
        employees.stream().collect(

                Collectors.groupingBy(e -> e.company,
                        Collectors.counting()
                )
        ).forEach((k, v) -> System.out.println(k + " " + v));
    }

    @Test
    public void company_with_max_pay() {
        String company = employees.stream().max(Comparator.comparingDouble(e -> e.salary))
                .map(e -> e.company).orElse(null);
        System.out.println(company);
    }

    @Test
    public void company_wise_avg_sal() {
        employees.stream().collect(

                        Collectors.groupingBy(
                                e -> e.company,
                                Collectors.averagingDouble(e -> e.salary)
                        )
                ).entrySet().stream().sorted(Map.Entry.comparingByValue())

                .forEach((entry) -> System.out.println(entry.getKey() + " " + entry.getValue()));
    }

    @Test
    public void company_wise_avg_sal_2() {
        employees.stream().collect(

                        Collectors.groupingBy(
                                e -> e.company,
                                Collectors.averagingDouble(e -> e.salary)
                        )
                ).entrySet().stream().sorted(Map.Entry.comparingByKey())
                .forEach((entry) -> System.out.println(entry.getKey() + " " + entry.getValue()));
    }

    @Test
  public void  top_3_dept_with_max_salary()
    {
        employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.maxBy(Comparator.comparingDouble(emp -> emp.salary))
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .limit(3)
                .forEach(entry -> {
                    // Unwrap the Optional for cleaner printing
                    entry.getValue().ifPresent(emp ->
                            System.out.println(entry.getKey() + " " + emp.salary)
                    );
                });

    }

    @Test
    public void groupByLocation()
    {
        employees.stream()
                .collect(Collectors.groupingBy(Employe::getLocation))
                .forEach((loc, emps) -> System.out.println(loc + ": " + emps));
    }
}
