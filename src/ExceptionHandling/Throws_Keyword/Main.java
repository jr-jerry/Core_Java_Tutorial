package ExceptionHandling.Throws_Keyword;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {
    static void main(String[] args)throws FileNotFoundException {
            f1();
    }
    public static void f1() throws FileNotFoundException {
        System.out.println("f1 method start ");
        FileNotFoundException fileNotFoundException =
                new FileNotFoundException();
        throw fileNotFoundException;
    }
}

