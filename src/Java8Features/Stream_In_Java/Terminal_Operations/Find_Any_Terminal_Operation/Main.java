package Java8Features.Stream_In_Java.Terminal_Operations.Find_Any_Terminal_Operation;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class Main {
    static void main(String[] args) {
        List<String> list = List.of("a", "b", "c", "d", "e", "f", "g", "h");
        IntStream intStream =IntStream.range(1, list.size());

        OptionalInt optional=intStream.filter(n->n%3==0).findAny();
        System.out.println(optional.getAsInt());
    }
}
