package WE_21_Nov.Practise1.Throw_vs_Throws;

import java.util.Optional;

public class Main {
    static void main(String[] args) {
        /**
         * NullPointerException
         */
        String name="Gautam";
//        name.length();

       Optional<String> box=Optional.empty();
       Optional<String> box2=Optional.of("Gautam");
       Optional<String> box3=Optional.ofNullable(name);

       if(box3.isPresent()){
           String value2=box3.get();
           System.out.println(value2.length());
       }else{
           System.out.println("name is null ");
       }
    }

}
