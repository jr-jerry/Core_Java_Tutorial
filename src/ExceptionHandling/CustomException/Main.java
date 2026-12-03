package ExceptionHandling.CustomException;

public class Main {
    static void main(String[] args) {
        String name="ga";
         try{
             if(name.length()<3){
                 throw new InsufficientLetterNameException("Name should have minimum 3 characters");
             }
         }catch (InsufficientLetterNameException e){
             System.out.println(e.getMessage());
         }
    }
}
/**
 * Runtime Exception --> Parent RuntimeException Class
 * CompileTime Exception -->Parent Exception Class
 */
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
