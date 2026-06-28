package generics;
class Box3<T extends Number>{

    T x;

    public Box3(T x) {
        this.x = x;
    }

    public T getX() {
        return x;
    }

    public void setX(T x) {
        this.x = x;
    }
}
public class Main3 {
    public static void main(String [] args){
        Box3 <Integer>b1=new Box3(4);
        Box3 <Integer>b2=new Box3(5.5);
//        Box3 <String>b3=new Box3("hello");//this gives error because t extends number and string is not under number hierarchy
    }
}
