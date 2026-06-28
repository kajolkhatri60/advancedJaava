package Collections;

import java.util.*;

public class Main3 {
    public static void main(String[] args) {
        Collection<String> list=new ArrayList<>();
        list.add("hello");
        list.add("world");
        list.add("world");
        list.add("abc");
        list.add("foo");
        list.add("abc");
        Set<String> dup=new HashSet<>();
        Set<String> unique=new HashSet<>();

        Iterator<String> iteratorTool=list.iterator();
        for(String s:list)
        {
            if(unique.contains(s)){
                dup.add(s);
                unique.remove(s);

            }
            else{
                unique.add(s);
            }
        }
        System.out.println("Duplicates");
        System.out.println(dup);
        System.out.println(unique);
    }
}
//You have a list of strings.suppose yyou want to know which words in the argument list occur only once and which occur more than once,but you do not want any duplicated printed our repeatedly
//hello,world,world,abc,foo,abc
//dups-world,abc
//uniques-hello,foo

