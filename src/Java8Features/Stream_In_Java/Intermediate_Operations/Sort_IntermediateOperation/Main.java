package Java8Features.Stream_In_Java.Intermediate_Operations.Sort_IntermediateOperation;

import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        /**
         * sorted intermediate operation
         */
        Stream<Integer> stream = Stream.of(11, -2, 3, 4, 5, 16, 7,-8, 9);
        Stream.of("AA","AB","AA","A","BA","AC","AB").sorted().forEach(System.out::println);

         stream.sorted().forEach(System.out::println);

    }
}
