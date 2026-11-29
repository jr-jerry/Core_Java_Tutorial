package String_Class.StringMethods;

import java.util.Locale;

public class Main {
    static void main(String[] args) {
        String str1="ABC";
        char ch=str1.charAt(2);

        String replacedString=str1.replace("B","D");
        System.out.println(replacedString);
        System.out.println(str1.toLowerCase());
        String str2="Aman Tyagi Ducat  Associate";
        String[] arr=str2.split(" ");



        System.out.println(str1.startsWith("C"));
        System.out.println(arr[2]);
    }
}
