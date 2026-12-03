package Java8Features.Stream_In_Java.Terminal_Operations.All_Match_Terminal_Operation;

import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        Stream<String> stream=Stream.of("Hello", "World","gautam","Ducat");

        boolean check=stream.allMatch(s->Character.isUpperCase(s.charAt(0)));
        System.out.println(check);
    }
}
