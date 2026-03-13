
public class A6 {
    public void abc() {
        System.out.println("abc at A");
    }
}
class MMM2 {
    public void ppp(A a) {
        System.out.println("yoohoo A");
    }
}
class B6 extends A {
    public void abc() {
        System.out.println("abc at B");
    }
}
class Test6 {
    public static void main(String[] args) {
        A a1 = new C();
        A a2 = new B();
        A a3 = new A();
        MMM2 m = new MMM2();
        m.ppp(a2);
        m.ppp(a1);
        m.ppp(a3);
    }
}
class C4 extends A {
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}


