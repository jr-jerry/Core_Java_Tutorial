package Java8Features.Stream_In_Java.Intermediate_Operations.Distinct_Intermediate_Operation;

import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        Stream<Integer> stream = Stream.of(1, 2, 3,1,2,5,4,3);
        stream
                .distinct()
                .forEach(System.out::println);
    }
}
