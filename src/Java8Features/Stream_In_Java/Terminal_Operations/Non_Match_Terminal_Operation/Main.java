package Java8Features.Stream_In_Java.Terminal_Operations.Non_Match_Terminal_Operation;

import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        Stream<String> stream=Stream.of("java","Hello","World","gautam","Ducat");

        boolean check=stream.noneMatch(s->s.length()==4);
        System.out.println(check);

    }
}
