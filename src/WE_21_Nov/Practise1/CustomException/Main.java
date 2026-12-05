package WE_21_Nov.Practise1.CustomException;

public class Main {
    static void main(String[] args) {
        System.out.println("Software Start");
        int no_of_employess=521;
        if(no_of_employess>500){
           MyCompileTimeExceptionV2 exception=new MyCompileTimeExceptionV2();
            try {
                throw exception;
            } catch (MyCompileTimeExceptionV2 e) {
                System.out.println("Handle compile time exception succesfully ! ");
            }
        }else{
            System.out.println("Everything is okay ! ");
        }
        System.out.println("Software End");
    }
}

class EmployeeAbove500Exception extends RuntimeException{
    public EmployeeAbove500Exception() {
        super();
    }
}
class MyCompileTimeExceptionV2 extends Exception{
    public MyCompileTimeExceptionV2() {
        super();
    }
}