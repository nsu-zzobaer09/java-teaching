class StaticKeyWord {
    static int a = 30;
    static int b;

    final double PI =3.1416;

    static {
        System.out.println("in static block, a: "+a);
        b = a*4;
        int c =10;
    }

    static void callMe(){
        System.out.println("this is a static method, a: "+a+" b: "+b);
    }
}


public class StaticKeyWordWithMain{
    public static void main(String[] args) {

        StaticKeyWord.callMe();

        System.out.println("PI: "+ Math.PI);    
    }
}


/*
    meth(i,j){
        i*=2;
        j/=2;
    }

    main(){
        a =15, b =20

        ob.meth(a,b)
    }
             xxxx
    [i=30][][a=15][j=10][][b=20][][]

*/
