package Java8Features.Stream_In_Java.Terminal_Operations.FindFirst_Terminal_Operation;

import java.util.List;
import java.util.Optional;

public class Main {
    static void main(String[] args) {
        List<Integer> list=List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Optional<Integer> optional= list.stream().filter(x->x%2==0).findFirst();
        Integer integer=optional.get();

        System.out.println(integer);
    }
}
