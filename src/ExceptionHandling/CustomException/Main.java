package ExceptionHandling.CustomException;

public class Main {
    static void main(String[] args) {
        System.out.println("Program started");
        try {
            throw new MyCompileTimeException();
        } catch (MyCompileTimeException e) {
            System.out.println("Handled exception "+e);
        }
    }
}

class InsufficientLetterNameException extends RuntimeException{
    public InsufficientLetterNameException(String message){
        super(message);
    }
}

class Above18Exception extends RuntimeException{
    public Above18Exception() {
        super();
    }
    public Above18Exception(String message) {
        super(message);
    }
}

class CustomeCompileTimeException extends Exception{
    public CustomeCompileTimeException() {
        super();
    }
}

class MyCustomeRuntimeException extends RuntimeException{
    public MyCustomeRuntimeException() {
        super();
    }
}
class MyCompileTimeException extends Exception{
    public MyCompileTimeException() {
        super();
    }
}