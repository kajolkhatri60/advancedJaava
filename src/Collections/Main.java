package Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        Collection <Integer>list=new ArrayList<>();
        Collection <Integer>list2=new ArrayList<>();

        list.add(2);
        list.add(3);
        list.add(4);
        list.add(8);
        list.add(9);

        //converting list of integers to array of integers ;
//        Object [] arr;
//        arr = list.toArray();
        //this is not array of integers this is array of objects so it is wrong


        Integer [] intarr=list.toArray(new Integer[list.size()]);


        for(Integer a:intarr)
        {
            System.out.println(a);
        }
//        Iterator<Integer> iteratorTool=list.iterator();
//        while(iteratorTool.hasNext())
//        {
//            int next=iteratorTool.next();
//            if(next%2==0)
//            {
//                iteratorTool.remove();
//            }
//        }
//        for(int num:list)
//        {
//            System.out.println(num);
//        }

    }
}
