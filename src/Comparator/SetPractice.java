package Comparator;

import java.util.HashSet;
import java.util.Set;

public class SetPractice {
    public static void main(String[] args) {
        Set<Product>productSet=new HashSet<>();
        Product p=new Product(1,"xyz",24,4);
        Product p2=new Product(2,"pqr",25,5);
        Product p3=new Product(3,"xy",1,3);
        Product p4=new Product(7,"mko",36,2);

        productSet.add(p);
        productSet.add(p2);
        productSet.add(p2);


    }
}
