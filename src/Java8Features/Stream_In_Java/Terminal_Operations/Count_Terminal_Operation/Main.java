package Java8Features.Stream_In_Java.Terminal_Operations.Count_Terminal_Operation;

import java.util.stream.IntStream;

public class Main {
    static void main(String[] args) {
        IntStream intStream = IntStream.rangeClosed(1, 101);
        Long count=intStream.filter(i -> i % 2 == 0).filter(i->i%4==0).count();
        System.out.println(count);

        IntStream intStream1 = IntStream.of(1, 10,1,2,3,5,6,2,12,34,2,4);
        Long uniqueCount=intStream1.distinct().count();

        System.out.println(uniqueCount);

    }
}
