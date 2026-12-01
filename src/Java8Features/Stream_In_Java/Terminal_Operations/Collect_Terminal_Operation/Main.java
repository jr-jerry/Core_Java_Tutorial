package Java8Features.Stream_In_Java.Terminal_Operations.Collect_Terminal_Operation;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        Stream<String> stringStream=Stream.of("Hello","World","Jeet","Mavi","Hanuman");
        IntStream intStream=IntStream.range(1,15);

       List<String> stringList= stringStream.map((string)->string.toUpperCase()).collect(Collectors.toList());
        System.out.println(stringList);
    }
}
