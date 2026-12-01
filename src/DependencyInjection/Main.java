package DependencyInjection;

public class Main {
    static void main(String[] args) {
        Engine e1=new Engine("Petrol",100);
        Car BMW=new Car("Car",e1);

        Engine e2=new Engine("petrol",400);
        Car nano=new Car("Nano",e2);
    }
}
