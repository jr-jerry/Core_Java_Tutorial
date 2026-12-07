package CollectionFramework.List.LinkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Introduction {
    static void main(String[] args) {
        List<String> list=new LinkedList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");

        /**
         * Primitive DataType: int,char,long,float,double,bool
         * Non-Primitive DataType: String,int[],Class,Character,Double,Float,Boolean
         */
        List<Integer> list2=new ArrayList<Integer>();
        list2.add(1);

        System.out.println(list);
    }
}
