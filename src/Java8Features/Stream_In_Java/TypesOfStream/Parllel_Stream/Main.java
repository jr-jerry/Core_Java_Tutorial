package Java8Features.Stream_In_Java.TypesOfStream.Parllel_Stream;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        long startingTime = System.currentTimeMillis();
        System.out.println("Program start at "+startingTime);
        IntStream stream= IntStream.range(1,1000);
//        stream.filter(i->i%2==0).forEach(System.out::println);



        stream.parallel().filter(i->i%2==0).forEach(System.out::println);

        long endTime=System.currentTimeMillis();

        long totalTime=endTime-startingTime;
        System.out.println("Program end at "+totalTime +"ms");
    }
}
