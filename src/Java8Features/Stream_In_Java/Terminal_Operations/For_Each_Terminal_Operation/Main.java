package Java8Features.Stream_In_Java.Terminal_Operations.For_Each_Terminal_Operation;

import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        LongStream longStream = LongStream.of(1L, 2L, 3L, 4L, 5L, 16L, 7L,-8, 9L);
        Stream<Product> stream_of_product=Stream.of(new Product(1230L,12L),new Product(250L,20L));

//        longStream.sorted().forEach((longData->System.out.println(longData)));

        stream_of_product.sorted().forEach((product)-> System.out.println(product));
    }
}
class Product implements Comparable<Product>{
    @Override
    public String toString() {
        return "Product{" +
                "price=" + price +
                ", size=" + size +
                '}';
    }
    private Long price;
    private Long size;
    public Product(Long price, Long size) {
        this.price = price;
        this.size = size;
    }

    @Override
    public int compareTo(Product secondProduct) {
        Product currentProduct=this;
        return currentProduct.price.compareTo(secondProduct.price);
    }
}