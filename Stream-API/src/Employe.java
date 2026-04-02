import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Employe {
    long empId;
    String name;
    String college;
    double salary;
    String dept;
    String company;
    String location;

    public Employe(long empId, String name, String college, double salary, String dept, String company, String location) {
        this.empId = empId;
        this.name = name;
        this.college = college;
        this.salary = salary;
        this.dept = dept;
        this.company = company;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getEmpId() {
        return empId;
    }

    public void setEmpId(long empId) {
        this.empId = empId;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Employe{" +
                "empId=" + empId +
                ", name='" + name + '\'' +
                ", college='" + college + '\'' +
                ", salary=" + salary +
                ", dept='" + dept + '\'' +
                ", company='" + company + '\'' +
                ", location='" + location + '\'' +
                '}';
    }

    public static void main(String[] args) {
        List<Employe> employees = employeeData();
//        separateOddAndEvenEmpId(employees);


    }




    static List<Employe> employeeData() {
        List<Employe> employees = new ArrayList<>();

        // Adding 20 employees to the list
        employees.add(new Employe(1, "John", "MIT", 50000, "IT", "Google", "California"));
        employees.add(new Employe(2, "Alice", "Stanford", 55000, "HR", "Facebook", "New York"));
        employees.add(new Employe(3, "Bob", "Harvard", 60000, "Finance", "Amazon", "Seattle"));
        employees.add(new Employe(4, "Charlie", "Yale", 62000, "IT", "Microsoft", "Texas"));
        employees.add(new Employe(5, "Daisy", "UCLA", 48000, "Sales", "Netflix", "California"));
        employees.add(new Employe(6, "Evan", "Princeton", 57000, "Marketing", "Tesla", "Nevada"));
        employees.add(new Employe(7, "Fiona", "Oxford", 61000, "Design", "Apple", "San Francisco"));
        employees.add(new Employe(8, "George", "Cambridge", 63000, "IT", "IBM", "Austin"));
        employees.add(new Employe(9, "Hannah", "IIT", 54000, "Engineering", "Infosys", "Bangalore"));
        employees.add(new Employe(10, "Ian", "NIT", 58000, "Development", "TCS", "Mumbai"));

        employees.add(new Employe(11, "Jane", "DU", 52000, "Support", "Wipro", "Delhi"));
        employees.add(new Employe(12, "Kevin", "JNU", 56000, "QA", "Accenture", "Hyderabad"));
        employees.add(new Employe(13, "Laura", "AMU", 49000, "HR", "Capgemini", "Pune"));
        employees.add(new Employe(14, "Mike", "BITS", 47000, "Finance", "Oracle", "Chennai"));
        employees.add(new Employe(15, "Nina", "SRM", 60000, "Management", "Google", "California"));
        employees.add(new Employe(16, "Oscar", "VIT", 61000, "R&D", "Adobe", "Noida"));
        employees.add(new Employe(17, "Paula", "Anna Univ", 53000, "Legal", "Deloitte", "Gurgaon"));
        employees.add(new Employe(18, "Quinn", "IGNOU", 59000, "Admin", "HCL", "Lucknow"));
        employees.add(new Employe(19, "Ryan", "IISC", 62000, "IT", "Intel", "Bangalore"));
        employees.add(new Employe(20, "Sophia", "SPPU", 64000, "Research", "Qualcomm", "Pune"));
        return employees;
    }
}
