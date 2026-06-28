package generics;
//
//class Box{
//    public Object getX() {
//        return x;
//    }
//
//    public void setX(Object x) {
//        this.x = x;
//    }
//
//    public Box(Object x) {
//        this.x = x;
//    }
//    public void printZerroth()
//    {
//        System.out.println(((String)this.x).charAt(0));
//    }
//
//    Object x;
//}



// now we move to the generics


class Box<T>{
    public T getX() {
        return x;
    }

    public void setX(T x) {
        this.x = x;
    }

    public Box(T x) {
        this.x = x;
    }
    public void printZerroth()
    {
        System.out.println(((String)this.x).charAt(0));
    }

    T x;
}



public class Main {
    public static void main(String[] args) {

//        Box b1=new Box(2);
//        Box b2=new Box("hello");
//        Box b3=new Box(4.2);
//        b2.printZerroth();

        //now we move to the generics

        Box <Integer>b1=new Box(2);
        Box <Double>b2=new Box(4.5);
        Box <String>b3=new Box("hello");
        b3.printZerroth();



    }
}