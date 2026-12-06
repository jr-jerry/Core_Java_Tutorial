package Java8Features.Stream_In_Java.FeatureOfStream;

import javax.swing.text.AsyncBoxView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        List list=new ArrayList<String>();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");


        Function<String,String> functionImpl=(string)->string.toUpperCase();
        Stream<Integer> stream=Stream.of(1,2,3,4,5);

        int[] arr=new int[]{1,2,3,4,5};
        Arrays.stream(arr).forEach(System.out::println);

        stream.forEach(System.out::println);

    }
}
