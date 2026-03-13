
public class A7 {
    public void abc() {
        System.out.println("abc at A");
    }
}
class MMM3 {
    public void ppp(A a) {
        if (a instanceof B)
            System.out.println("yoohoo B");      else
        if (a instanceof C)
            System.out.println("yoohoo C");          else
        if (a instanceof A)
            System.out.println("yoohoo A");
    }
}
 class B7 extends A {
    public void abc() {
        System.out.println("abc at B");
    }
}
 class Test7 {
    public static void main(String[] args) {
        A a1 = new C();
        A a2 = new B();
        A a3 = new A();
        MMM3 m = new MMM3();
        m.ppp(a2);
        m.ppp(a1);
        m.ppp(a3);
    }
}
 class C5 extends A {
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}


