package Java8Features.Stream_In_Java.Intermediate_Operations.Multiple_Intermediate_Operations;

import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        Stream<Integer> stream = Stream.of(1, 2, 1,3,5,-9,2, 4, 5, 6, -7, 8, -9);

        stream
                .sorted()
                .distinct()
                .map(x->x*x)
                .filter(x->x>20)
                .skip(4)
                .forEach(System.out::println);
    }
}
