package Java8Features.Stream_In_Java.Intermediate_Operations;

import java.util.List;
import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        Stream<Integer> stream = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        /**
         * Apply terminal Operation
         */
        stream.forEach((number)-> System.out.println(number));

        /**
         * Intermediate Operation
         */
        stream= Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> newList=stream.filter(number->number % 2 == 0).filter((number)->number>5).toList();
        System.out.println(newList);
    }
}
