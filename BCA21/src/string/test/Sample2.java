package string.test;

public class Sample2 {
    public static void main(String[] args) {
        int a =10;
        int b =0;
        try {
            System.out.println(a/b);
        }
        catch(ArithmeticException e) {
            System.out.println(e);
        }
        finally {
            System.out.println("Namasthe bayii or behenoo");
        }
    }
}
