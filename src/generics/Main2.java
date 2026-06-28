package generics;

class Pair <K,V>{
    public K getK() {
        return k;
    }

    public void setK(K k) {
        this.k = k;
    }

    private K k;
    private V v;
    Pair(K k,V v)
    {
        this.k=k;
        this.v=v;
    }

    public V getV() {
        return v;
    }

    public void setV(V v) {
        this.v = v;
    }
    public String toString(){
        return k+" "+v;
    }
}
public class Main2 {
    public static void main(String [] args){

        Pair <Integer,Integer> p1=new Pair(2,"hello");
        Pair <Integer,Integer>p2=new Pair(2,2);
        Utility.compare(p1,p2);
    }
}
