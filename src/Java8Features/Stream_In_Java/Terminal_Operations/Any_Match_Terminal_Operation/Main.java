package Java8Features.Stream_In_Java.Terminal_Operations.Any_Match_Terminal_Operation;

import java.util.stream.IntStream;

public class Main {
    static void main(String[] args) {
        IntStream intStream = IntStream.rangeClosed(1, 10);
        boolean check=intStream.anyMatch(i->i==2);
        System.out.println(check);
    }
}
