package Java8Features.Stream_In_Java.Intermediate_Operations.Skip_Intermediate_Operation;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        IntStream intStream = IntStream.rangeClosed(11, 20);

        Stream<Integer> stream=Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

//        intStream.skip(2).forEach(System.out::println);
//        stream.skip(2).map(x->x*2).forEach(System.out::println);
        intStream.skip(5) .map(x->x*2).forEach(System.out::println);
    }
}
