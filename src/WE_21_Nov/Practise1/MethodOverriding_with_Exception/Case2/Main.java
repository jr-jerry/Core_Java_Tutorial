package WE_21_Nov.Practise1.MethodOverriding_with_Exception.Case2;

import java.io.FileNotFoundException;

public class Main {
    static void main(String[] args) {
        Parent2Class parent2Class=new Child6Class();
//        parent2Class.m2();
    }
}

class Parent2Class {
    public void m2() throws Exception{
        System.out.println("m2 method invoke ! ");
    }
}
class Child5Class extends Parent2Class {
    @Override
    public void m2() {
        System.out.println("m2 method invoke !  from child5class");
    }
}
class Child6Class extends Parent2Class {
    @Override
    public void m2() {
//        throw new FileNotFoundException();
    }
}