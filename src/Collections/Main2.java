package Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

class Student{
    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name=" + name +
                ", rollno=" + rollno +
                '}';
    }

    int rollno;

    public Student(String name,int rollno) {
        this.name = name;
        this.rollno=rollno;
    }
}
public class Main2 {
    public static void main(String[] args) {


        Student s1=new Student("kajol",13);
        Student s2=new Student("eshika",12);
        Student s3=new Student("shwete",13);

        Collection<Student> list=new ArrayList<>();
        Iterator<Student> iteratorTool=list.iterator();

        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.remove(s3);
        for(Student s:list)
        {
            System.out.println(s);
        }

        //to convert this list to student arrayy then :
        Student [] sarr=list.toArray(new Student[list.size()]);
        //second type
//        Student [] sarr=list.toArray(new Student[0]);
        //we are passing new Integer[0] as sample to which the function has to convert and
        // return internally it is the forloop which starts from 0 and converts


        //normal hashset
        //linked hashset
        // tree set

        //linked hashset will preserve order of insertion
        //treeset will preserved sorted order(using red black trees)
        //add returns whether it was able to add or not



    }
}
