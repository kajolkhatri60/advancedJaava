package Comparator;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        //create priority queue of products with highest prize being the highest price being the highest priority
//        Queue<Product>productQueue=new PriorityQueue<>(new PriceComparator());
        //we can do this using functional interfaces
        Queue<Product>productQueue=new PriorityQueue<>((a,b)->a.price-b.price);

        Product p=new Product(1,"xyz",24,4);
        Product p2=new Product(2,"pqr",25,5);
        Product p3=new Product(3,"xy",1,3);
        Product p4=new Product(7,"mko",36,2);
        productQueue.offer(p);
        productQueue.offer(p2);
        productQueue.offer(p3);
        productQueue.offer(p4);
        System.out.println(productQueue.peek());

    }
}

//funcional interfaces
//lambdas are used for functional interfaces
