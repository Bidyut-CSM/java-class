class Employee {
    String name;
    Employee(String name) {
        this.name = name;
    }
}
class Department {
    String departmentName;
    Employee employee;  // HAS-A relationship
    Department(String departmentName, Employee employee) {
        this.departmentName = departmentName;
        this.employee = employee;
    }
    void display() {
        System.out.println("Department: " + departmentName);
        System.out.println("Employee: " + employee.name);
    }
}
public class Javaclass42 {
    public static void main(String[] args) {
        System.out.println("Java Class 42. Aggregation in Java");
        Employee emp = new Employee("Rahul");
        Department dept = new Department("IT", emp);

        dept.display();
    }
}