
public class A1 {
    int x;
    String y;
    public A1() {
        System.out.println("con A1");
    }
    public A1(int x1) {
        System.out.println("con A2");
    }
    public void abc() {
        System.out.println("abc at A");
    }
}
class B extends A {
    public B() {
        System.out.println("con B");
    }
}
class Test1 {
    public static void main(String[] args) {
        B  b = new B();
        b.abc();
    }
}

