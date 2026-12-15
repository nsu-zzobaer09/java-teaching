abstract class DispatchShape{
    int l,w;
    DispatchShape(int l, int w){
        this.l =l;
        this.w = w;
    }
    abstract void area();
}

class DispatchSquare extends DispatchShape{
    DispatchSquare(int a){
        super(a,a);
    }

    void area(){
        System.out.println("Square area: "+(l*w));
    }
    
}



class DispatchTriangle extends DispatchShape{
    DispatchTriangle(int a, int b){
        super(a,b);
    }

    void area(){
        System.out.println("Triangle area: "+(0.5*l*w));
    }
}


public class Dynamic_method_dispatch {
    public static void main(String[] args) {

        // DispatchShape DS = new DispatchShape(123, 1541);

        DispatchShape DS;

        DispatchSquare SQR = new DispatchSquare(5);
        DispatchTriangle TR = new DispatchTriangle(2, 8);

        DS = SQR;
        DS.area();
        DS = TR;
        DS.area();

        // SQR.area();
        // TR.area();
    }
}
