
class A5 {
    public void abc() {
        System.out.println("abc at A");
    }
}

class MMM {
    public void ppp(B b) {
        System.out.println("yoohoo B");
    }

    public void ppp(C c) {
        System.out.println("yoohoo C");
    }
}

class B5 extends A {
    public void abc() {
        System.out.println("abc at B");
    }
}

class C3 extends A {
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}

class Test5 {
    public static void main(String[] args) {

        B b1 = new B();
        C c1 = new C();

        MMM m = new MMM();

        m.ppp(c1);
        m.ppp(b1);

    }
}

