class A4 {
    int x;
    String y;

    public void abc() {
        System.out.println("abc at A");
    }
}

class C2 extends A {
    public void abc(int y) {
        System.out.println("abc at C " + y);
    }
}

class B4 extends A {
    public void abc() {
        System.out.println("abc at B");
    }
}

class Test4 {
    public static void main(String[] args) {

        B b = new B();
        C c = new C();

        A a1 = new A();
        A a2 = new B();
        A a3 = new C();

        b.abc();
        c.abc();
        c.abc(5);
        a1.abc();
        a2.abc();
        a3.abc();
    }
}