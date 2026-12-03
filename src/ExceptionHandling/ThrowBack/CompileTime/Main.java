package ExceptionHandling.ThrowBack.CompileTime;

import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    static void main(String[] args) {
        try{
            f1();
        }catch(Exception e){
            System.out.println("Exception caught here ");
        }
    }
    public static void f1() throws FileNotFoundException {
        System.out.println("f1 method start ");
        FileNotFoundException fileNotFoundException =
                new FileNotFoundException();
        throw fileNotFoundException;
    }
}
