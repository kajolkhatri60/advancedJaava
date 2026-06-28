package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class StudentNX implements Comparable<StudentNX>{
    public StudentNX(String name,int rollno) {
        this.name=name;
        this.rollno=rollno;
    }

    String name;
    int rollno;
    public int compareTo(StudentNX s){
    if (this.rollno>s.rollno){
        return 1;
    }
    else if(this.rollno<s.rollno){
        return -1;
    }
    else{
        return this.name.compareTo(s.name);
    }
    }
}
public class StudentComparable {
    public static void main(String[] args) {


        StudentNX student1=new StudentNX("kajol",12);
        StudentNX student2=new StudentNX("Eshika",1);
        StudentNX student3=new StudentNX("sakshi",1);
        List<StudentNX> students=new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);
        Collections.sort(students);
        for(StudentNX s:students){
            System.out.println(s.name);
        }


    }
}
//wajp to create class Enplouee(id,firstname,lastname,salary) .Create a list of employees .sort the emplouee as followsd:
//sort by salary decending order
//if same salary sort by lastname
//if same lastnamej sort by first name
//print all details using to string

