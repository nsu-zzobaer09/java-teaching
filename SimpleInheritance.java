class A{
    public int i,j;
    public void Showij(){
        System.out.println("value of i and j: "+ i + " "+ j);
    }
}

class B extends A{
    public int k;
    public void ShowK(){
        System.out.println("value of k: "+ k);
    }
}


class C extends A{
    private double c_double;
    private String name;

    public void setC_double(double c_double){
        this.c_double = c_double;
    }
    public double getC_double(){
        return c_double;
    }

    public void setName(String name){
        this.name = name;
    }
    public void ShowInfo(){
        System.out.println("value of c_double: "+ c_double);
        System.out.println("My name is: "+name);
    }
}


class D extends C{
    String colorOfC;

    public void Show_sum(){
        System.out.println("sum of i, j and C: "+(i +j+getC_double()));
    }

    public void showColor(){
        System.out.println("color of C: "+ colorOfC);
    }
}



public class SimpleInheritance {
    public static void main(String[] args) {
        A objA = new A();
        B objB = new B();
        C objC = new C();
        D objD = new D();


        // A

        objA.i = 23;
        objA.j = 72;
        objA.Showij();


        // B

        objB.i = 223;
        objB.j = -1;
        objB.k = -72;
        objB.Showij();
        objB.ShowK();

        //C

        objC.i = 293;
        objC.j = 11;
        objC.setC_double(55.234);
        objC.setName("Diyan");
        objC.Showij();
        objC.ShowInfo();

        // D
        objD.i = 11;
        objD.j = 33;
        objD.setC_double(2325.2342);
        objD.colorOfC = "Red";
        objD.setName("Diyan");
        objD.Showij();
        objD.ShowInfo();
        objD.showColor();
        objD.Show_sum();
    }
}



/*

            [A]
            / \
          [B] [C]
               /
              [D]     
*/