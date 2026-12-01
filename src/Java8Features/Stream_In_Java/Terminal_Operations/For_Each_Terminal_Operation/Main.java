package Java8Features.Stream_In_Java.Terminal_Operations.For_Each_Terminal_Operation;

import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class Main {
    static void main(String[] args) {

        LongStream longStream = LongStream.of(1L, 2L, 3L, 4L, 5L, 16L, 7L,-8, 9L);

        longStream.forEach((longData->System.out.println(longData)));
    }
}
