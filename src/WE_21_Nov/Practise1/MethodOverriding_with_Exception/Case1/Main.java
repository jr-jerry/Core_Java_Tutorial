package WE_21_Nov.Practise1.MethodOverriding_with_Exception.Case1;

public class Main {
    static void main(String[] args) {
        ParentClass parentClass = new ChildClass();
        parentClass.m1();
    }
}
class ParentClass {
    public void m1() {
        System.out.println("M1 method from parent class");
    }
}
class ChildClass extends ParentClass {
    @Override
    public void m1() {
        System.out.println("Child method implement parent method");
        throw new RuntimeException();
    }
}
class ChildClass2 extends ParentClass {
//    @Override
//    public void m1() throws Exception {
//        throw new Exception();
//    }
}