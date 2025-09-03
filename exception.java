package p1;

public class exception {
    public static void main(String[] args) {
        System.out.println("jiii");
        System.out.println("jikloshi");
        System.out.println(200/0);
        int a;
        int b=24;
        int c=26;
        System.out.println("55ttttoorork");
        try{
            a=c+b;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
