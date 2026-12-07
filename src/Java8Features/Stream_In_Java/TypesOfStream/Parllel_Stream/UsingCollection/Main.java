package Java8Features.Stream_In_Java.TypesOfStream.Parllel_Stream.UsingCollection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    static void main(String[] args) {


      long startTime = System.currentTimeMillis();

                List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);

                numbers.parallelStream().forEach(n -> System.out.println(n + " Thread :Name : " + Thread.currentThread().getName()));
//        numbers.stream().forEach((data)->System.out.println("Current Thread "+Thread.currentThread().getName()+": "+data));
                long endTime = System.currentTimeMillis();
                System.out.println("Time taken: " + (endTime-startTime)+" ms");

    }
}
