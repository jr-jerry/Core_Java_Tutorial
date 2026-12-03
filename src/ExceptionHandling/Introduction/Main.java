package ExceptionHandling.Introduction;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        FileNotFoundException fileNotFoundException = new FileNotFoundException("File not found");
        try{
            System.exit(1);

          throw new SQLException("SQL exception aay hai");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Always Execute exception aay ya naa aae ! ");
        }
    }
}
