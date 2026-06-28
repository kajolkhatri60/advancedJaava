package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee>{
    int id;

    public Employee(String firstname, String lastname, int salary, int id) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.salary = salary;
        this.id = id;
    }

    String firstname;
    String lastname;
    int salary;
    public int compareTo(Employee e){

        if(e.salary-this.salary==0){
           if(e.lastname.compareTo(this.lastname)==0){
               return this.firstname.compareTo(e.firstname);
           }
           else{
               return this.lastname.compareTo(e.lastname);
           }
        }
        else{
            return e.salary-this.salary;
        }

    }
    public void toString(Employee e){
        System.out.println(e.firstname+" "+e.lastname+" "+e.salary);
    }
}
public class EmployeeComparable {
    public static void main(String[] args) {

        Employee e1 = new Employee("John", "Smith", 70000, 1);
        Employee e2 = new Employee("Alex", "Brown", 90000, 2);
        Employee e3 = new Employee("David", "Smith", 70000, 3);
        Employee e4 = new Employee("Mike", "Brown", 90000, 4);
        Employee e5 = new Employee("Adam", "Brown", 70000, 5);

        List<Employee> employeeList=new ArrayList<>();
        employeeList.add(e1);
        employeeList.add(e2);
        employeeList.add(e3);
        employeeList.add(e4);
        employeeList.add(e5);
        Collections.sort(employeeList);
        for(Employee e:employeeList){
            e.toString(e);
        }

    }

}
