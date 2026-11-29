package String_Class;

public class StringBuilder_Introduction {
    static void main(String[] args) {
        String nm="Naman";
        StringBuilder sb=new StringBuilder(nm);

        sb.append("Menna");
        sb.append(" Associate");
        sb.append(" Ducat ");

        nm=sb.toString();


        System.out.println("nm --> "+nm);
    }
}
