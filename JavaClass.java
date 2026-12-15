import java.util.Random;

class Shape{
    double height,width,weight,depth;
    String color;

    Shape(double height, double width, double depth){
        System.out.println("Constructor created");
        this.height=height;
        this.width=width;
        this.depth=depth;
        System.out.println(this.getVolume());
    }

    public double getVolume(){
        double volume = height*width*depth;
        return volume;
    }
}

public class JavaClass {
    public static void main(String[] args) {
        Random r = new Random();
        Shape s = new Shape(r.nextDouble()*100,r.nextDouble()*100,r.nextDouble()*100);
        Shape m = s;

        System.out.println(m.getVolume());
        System.out.println("in main");

    }
}

// [][][][][][s,m][][][][][][]