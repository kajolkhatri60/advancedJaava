package Collections;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        sc.nextLine();
        int count=0;
        Set<String> left=new HashSet<>();
        Set<String> right=new HashSet<>();

        for(int i=0;i<num;i++)
        {
            String l=sc.next();
            String r=sc.next();
//            if(!unique.contains(s))
//            {
//                unique.add(s);
//                count++;
//                System.out.println(count);
//            }
//            else{
//                System.out.println(count);
//            }

            if(!left.contains(l) || !right.contains(r))
            {
                count++;
                System.out.println(count);
                left.add(l);
                right.add(l);
            }
            else{
                System.out.println(count);
            }

        }
    }
}

