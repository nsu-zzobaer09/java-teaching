package Interface;

interface IFF{

    void area(int a, int b);
    void volume(int a, int b,int c);
    void perimeter(int r);

}


interface IFF1{

    int k = 10;

    void area1(int a, int b);
    void volume1(int a, int b,int c);
    void perimeter1(int r);

}

interface IFF2{

    public void area2(int a, int b);
    public void volume2(int a, int b,int c);
    public void perimeter2(int r);

}


class Implement_Interface implements IFF, IFF1, IFF2{

    @Override
    public void area(int a, int b) {
        System.out.println("Area: " + (a * b));
    }

    @Override
    public void volume(int a, int b, int c) {
        System.out.println("Volume: " + (a * b * c));
    }

    @Override
    public void perimeter(int r) {
        System.out.println("Circumference: " + (2 * Math.PI * r));
    }
    @Override
    public void area1(int a, int b) {
        System.out.println("Area: " + (a * b));
    }

    @Override
    public void volume1(int a, int b, int c) {
        System.out.println("Volume: " + (a * b * c));
    }

    @Override
    public void perimeter1(int r) {
        System.out.println("Circumference: " + (2 * Math.PI * r));
    }
    @Override
    public void area2(int a, int b) {
        System.out.println("Area: " + (a * b));
    }

    @Override
    public void volume2(int a, int b, int c) {
        System.out.println("Volume: " + (a * b * c));
    }

    @Override
    public void perimeter2(int r) {
        System.out.println("Circumference: " + (2 * Math.PI * r));
    }


    public void showK(){
        System.out.println(k);
    }

}

public class Interface1 {
    IFF imp = new Implement_Interface();
}



// start from slide 23