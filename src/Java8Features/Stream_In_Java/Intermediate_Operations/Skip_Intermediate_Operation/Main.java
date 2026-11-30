package Java8Features.Stream_In_Java.Intermediate_Operations.Skip_Intermediate_Operation;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        IntStream intStream = IntStream.rangeClosed(11, 20);

        intStream.skip(2).forEach(System.out::println);
    }
}
