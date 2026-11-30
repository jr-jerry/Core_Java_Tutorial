package WE_2_PM.CollectionFramework.Comparator;

import java.util.Comparator;
import java.util.TreeSet;

public class Main {
    static void main(String[] args) {
        Laptop loq=new Laptop(150000,95,18,1);
        Laptop mac=new Laptop(200000,100,10,24);

        TreeSet<Laptop> treeSet=new TreeSet<>(new Laptop());
        treeSet.add(loq);
        treeSet.add(mac);

        System.out.println(treeSet);
    }
}
class Laptop implements Comparable<Laptop>,Comparator<Laptop>{
    @Override
    public String toString() {
        return "Laptop{" +
                "price=" + price +
                ", performance=" + performance +
                ", screen=" + screen +
                ", batteryCapacity=" + batteryCapacity +
                '}';
    }
    public Laptop(){

    }
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPerformance() {
        return performance;
    }

    public void setPerformance(double performance) {
        this.performance = performance;
    }

    public int getScreen() {
        return screen;
    }

    public void setScreen(int screen) {
        this.screen = screen;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    private double price;

    public Laptop(double price, double performance, int screen, int batteryCapacity) {
        this.price = price;
        this.performance = performance;
        this.screen = screen;
        this.batteryCapacity = batteryCapacity;
    }

    private double performance;
    private int screen;
    private int batteryCapacity;

    @Override
    public int compareTo(Laptop nextObj) {
        if(this.price<nextObj.price){
            return -1;
        }else if(this.price>nextObj.price){
            return 1;
        }
        return 0;
    }
    @Override
    public int compare(Laptop o1, Laptop o2) {
        if(o1.getScreen()<o2.getScreen()){
            return -1;
        }else if(o1.getScreen()>o2.getScreen()){
            return 1;
        }
        return 0;
    }
}

class CompareOnBatter implements Comparator<Laptop> {
    @Override
    public int compare(Laptop o1, Laptop o2) {
        if(o1.getBatteryCapacity()<o2.getBatteryCapacity()){
            return -1;
        }else if(o1.getBatteryCapacity()>o2.getBatteryCapacity()){
            return 1;
        }
        return 0;
    }
}