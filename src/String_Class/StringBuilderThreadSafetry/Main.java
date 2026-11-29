package String_Class.StringBuilderThreadSafetry;

public class Main {
    static void main(String[] args) throws InterruptedException {
        /**
         * StringBuffer-->"1"
         * Thread 1 -> 10 (1) -->append -->StringBuffer
         *  StringBuffer length--> 11
         * Thread 2 -> 10(1) --> append -->StringBuffer
         *  StringBuffer length --> 21 (1 1 1 1 1 11 1 1 ... 1 )<--- 21
         */

        StringBuffer sb=new StringBuffer("1");
        ResourceString resourceString=new ResourceString(sb);
        Thread t1=new Thread(
                ()->{
                    for(int i=0;i<1000;i++)
                        resourceString.addString("1");
                }
        );
        Thread t2=new Thread(
                ()->{
                    for(int i=0;i<1000;i++)
                        resourceString.addString("1");
                }
        );
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(resourceString.getLength());
    }
}
class ResourceString{
    private StringBuffer sb;

    public ResourceString(StringBuffer sb){
        this.sb=sb;
    }
    public void addString(String str){
        sb.append(str);
    }
    public int getLength(){
        return sb.toString().length();
    }
}
