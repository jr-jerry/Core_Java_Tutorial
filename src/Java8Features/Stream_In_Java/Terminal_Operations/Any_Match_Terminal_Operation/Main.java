package Java8Features.Stream_In_Java.Terminal_Operations.Any_Match_Terminal_Operation;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        IntStream intStream = IntStream.rangeClosed(1, 10);
        boolean check=intStream.anyMatch(i->i==2);
        System.out.println(check);


        TestPerson p1=new TestPerson("Gautam",59L);
        TestPerson p2=new TestPerson("Daniel",23L);
        TestPerson p3=new TestPerson("Aditya",58L);
        TestPerson p4=new TestPerson("Jack",48L);
        boolean avaliable= Stream.of(p1,p2,p3,p4).anyMatch((person)->person.getHeight()>50L);
        System.out.println(avaliable);
    }
}
class TestPerson{
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getHeight() {
        return height;
    }

    public void setHeight(Long height) {
        this.height = height;
    }

    private String name;
    private Long height;

    public TestPerson(String name, Long height) {
        this.name = name;
        this.height = height;
    }
}