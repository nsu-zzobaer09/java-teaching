class A_FINAL {
    final void meth() {
        System.out.println("This is a final method.");
    }
}

class B_FINAL extends A_FINAL {
    // void meth() { // ERROR! Can't override.
    //     System.out.println("Illegal!");
    // }
}


public class FinalMethod {
    public static void main(String[] args) {
        A_FINAL af = new A_FINAL();

        af.meth();

        B_FINAL bf = new B_FINAL();

        bf.meth();
    }
}
