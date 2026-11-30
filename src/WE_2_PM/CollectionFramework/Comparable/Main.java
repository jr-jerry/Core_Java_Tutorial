package WE_2_PM.CollectionFramework.Comparable;

import java.util.Comparator;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {
    static void main(String[] args) {
        Tv Lg=new Tv(74,8000);
        Tv sony=new Tv(24,24000);

        TreeSet<Tv> treeSet=new TreeSet<Tv>(new Tv());
        treeSet.add(Lg);
        treeSet.add(sony);

        System.out.println(treeSet);
        /**
         * Comparable , Comparator !
         */

    }
}
class Tv implements Comparable<Tv>, Comparator<Tv> {

    public int getScreenSize() {
        return screenSize;
    }
    public Tv(){}
    public void setScreenSize(int screenSize) {
        this.screenSize = screenSize;
    }



    private int screenSize;

    @Override
    public String toString() {
        return "Tv{" +
                "screenSize=" + screenSize +
                ", price=" + price +
                '}';
    }

    public Tv(int screenSize, double price) {
        this.screenSize = screenSize;
        this.price = price;
    }

    private double price;


    @Override
    public int compareTo(Tv o) {
        if(this.screenSize<o.screenSize){
            return -1;
        }else if(this.screenSize>o.screenSize){
            return 1;
        }else{
            return 0;
        }
    }

    @Override
    public int compare(Tv o1, Tv o2) {
        if(o1.price<o2.price){
            return -1;

        }else if(o1.price>o2.price){
            return 1;
        }else{
            return 0;
        }
    }
}
