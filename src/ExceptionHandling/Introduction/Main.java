package ExceptionHandling.Introduction;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        System.out.println("Program Started");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter First Value:");

        int a=sc.nextInt();
        System.out.println("Enter Second Value:");

        int b=sc.nextInt();
        System.out.println("Before c=a/b line");
        try{
            int c=a/b;
            System.out.println("after divide C: "+c);
        }catch(Exception e){
            e.printStackTrace();
        }

        System.out.println("after c=a/b line");
        System.out.println("Program end ");
    }
}
