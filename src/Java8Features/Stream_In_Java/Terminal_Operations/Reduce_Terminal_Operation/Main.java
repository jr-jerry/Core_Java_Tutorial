package Java8Features.Stream_In_Java.Terminal_Operations.Reduce_Terminal_Operation;

import java.util.Optional;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class Main {
    static void main(String[] args) {
        LongStream longStream = LongStream.rangeClosed(1L, 10L);
       OptionalLong optionalSum= longStream.reduce((a, b)->Long.sum(a,b));

       if(optionalSum.isPresent()){
           System.out.println(optionalSum.getAsLong());
       }else{
           System.out.println("Doesn't exist");
       }

        IntStream integerStream = IntStream.rangeClosed(1,10);
        OptionalInt optional=integerStream.reduce((a, b)->Integer.max(a,b));

        System.out.println(optional.getAsInt());
    }
}
