package ExceptionHandling.Introduction;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        FileNotFoundException fileNotFoundException = new FileNotFoundException("File not found");
        try{
            throw fileNotFoundException;

        }catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }
    }
}
