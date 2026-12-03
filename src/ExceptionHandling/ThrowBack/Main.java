package ExceptionHandling.ThrowBack;

public class Main {
    static void main(String[] args) {
        System.out.println("Main method start ");

        try{
            f1();
        }catch (Exception e){
            System.out.println("Main method exception handle " );
            throw e;
        }
        System.out.println("Main method end");
    }
    public static void f1(){
        System.out.println("f1 method start ");
        ArithmeticException e=new ArithmeticException();
        try{
            throw e;
        }catch (Exception e1){
            e1.getMessage();
            System.out.println("f1 method exception handle " );
            throw e1;
        }
    }
}
