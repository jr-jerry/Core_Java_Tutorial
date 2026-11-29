package ExceptionHandling.FinallyBlock;

public class Main {
    static void main(String[] args) {
        int a=10;
        int b=10;

        try{
            System.out.println("Try block executed");
            int c=a/b;
            System.out.println("c "+c);
        }catch(Exception e){
            System.out.println("Exception block executed");
            System.out.println("Exception Caught here ");
        }finally{
            System.out.println("finally Block Executed ");
        }
    }
}
