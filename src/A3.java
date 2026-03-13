
public class A3 {
    int x;
    String y;
    public A3() {
        System.out.println("con A1");
    }
    public A3(int x1) {
        System.out.println("con A2");
    }
    public void abc() {
        System.out.println("abc at A");
    }
}
class C extends A {
    public C() {
        System.out.println("con C");
    }
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}
class B3 extends A {    public B3() {
    System.out.println("con B");
}
    public void abc() {
        System.out.println("abc at B");
    }
}
class Test3 {
    public static void main(String[] args) {
        B  b = new B();
        C c = new C();
        b.abc();
        c.abc();
        c.abc(5);
    }
}

