package ExceptionHandling.ChainedException;

import java.io.FileNotFoundException;

public class Main {
    static void main(String[] args) {
        FileNotFoundException fnf = new FileNotFoundException();
        fnf.initCause(new NullPointerException());
        try {
            throw fnf;
        }catch(FileNotFoundException e){
            System.out.println("Primary Exception "+e);
            System.out.println("Initial cause of exception"+e.getCause());
        }
    }
}
