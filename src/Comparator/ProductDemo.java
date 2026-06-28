package Comparator;

import java.util.*;


class RatingComparator implements Comparator<Product> {
    public int compare(Product a,Product b){
        return b.rating-a.rating;
    }
}
class PriceComparator implements Comparator<Product>{
    public int compare(Product a,Product b){
        return a.price- b.price;
    }
}


class NameComparator implements Comparator<Product>{
    public int compare(Product a,Product b){
        return (a.name.compareTo(b.name)==0)?a.id-b.id:a.name.compareTo(b.name);
    }
}

class Product{
    int id;
    String name;
    int price;
    int rating;
    @Override
    public boolean equals(Object o){
        if(o==null || getClass()!=o.getClass()) return false;
        Product product =(Product) o;
        return id==product.id;
    }
    @Override
    public int hashCode(){
        return Objects.hashCode(id);
    }
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", rating=" + rating +
                '}';
    }

    public Product(int id, String name, int price, int rating) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.rating =rating;
    }
}
public class ProductDemo {
    public static void main(String[] args) {

        Product p=new Product(1,"xyz",24,4);
        Product p2=new Product(2,"pqr",25,5);
        Product p3=new Product(3,"xy",1,3);
        Product p4=new Product(7,"mko",36,2);
        Scanner sc=new Scanner(System.in);
        int op=sc.nextInt();

        List<Product> productList=new ArrayList<>();
        productList.add(p);
        productList.add(p2);
        productList.add(p3);
        productList.add(p4);
        Comparator<Product> productComparator;

        if ((op == 1)) {
//            Collections.sort(productList, new PriceComparator());
            productComparator=new PriceComparator();
        } else {
            if ((op == 2)) {
                productComparator=new RatingComparator();
            } else {
//                Collections.sort(productList, new NameComparator());
                productComparator=new NameComparator();

            }
        }
       productList.sort(productComparator);

        for(Product a:productList) System.out.println(a.toString());

    }
}


//create a software version class ,the class should take a version string in its constructor example:"1.2.3","2.0","1.10."
//create an array list of objecs of this class and sort these versions from oldest to newest
