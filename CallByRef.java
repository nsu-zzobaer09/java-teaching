class TestT{

    int a,b;

    TestT(int i, int j){
        a = i;
        b = j;
    }


    void meth(TestT o){
        o.a *=2;
        o.b /= 2;
    }
}


public class CallByRef {
    public static void main(String[] args) {
        TestT ob = new TestT(30, 40);
        System.out.println("a: "+ob.a+" b: "+ob.b);
        ob.meth(ob);
        System.out.println("a: "+ob.a+" b: "+ob.b);
    }
}

//    ob = xxxxxxxx
// [][][][ob(60,20)][][]
