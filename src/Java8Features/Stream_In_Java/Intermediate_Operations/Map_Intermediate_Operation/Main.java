package Java8Features.Stream_In_Java.Intermediate_Operations.Map_Intermediate_Operation;

import java.util.function.Function;
import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        Stream<Integer> stream=Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        /**
         * Apply map intermediate operation
         */
        stream.map((data)->{return data*2;}).forEach(data-> System.out.println(data));
    }
}
