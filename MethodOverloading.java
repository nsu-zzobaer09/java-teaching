class Overloading{
    void test(){ //1
        System.out.println("No Parameter");
    }
    void test(int a){ //2
        System.out.println("Parameter a: "+a);
    }
    void test(int a, int b){ //3
        System.out.println("Parameter a and b: "+a+" "+b);
    }
    double test(double a,double b){ //4
        System.out.println("Double Parameter a and b: "+a+" "+b);
        return 1.0*a*b;
    }
    boolean test(int c,int b, double a){
        System.out.println("jadhfjhadkjs hfklj");
        return false;
    }
}


class Box{
    private int height, width, depth;

    Box(){
        this.height=1;
        this.width=1;
        this.depth=1;
    }
    Box(int height){
        this.height=height;
        this.width=1;
        this.depth=1;
    }
    Box(int height,int width){
        this.height=height;
        this.width=width;
        this.depth=1;
    }

    Box(int height, int width, int depth){
        this.height = height;
        this.width  = width;
        this.depth = depth;
    }


    public int getHeight(){
        return height;
    }
    public int getWidth(){
        return width;
    }
    public int getDepth(){
        return depth;
    }

    public void setHeight(int height){
        this.height = height;
    }
    public void setWidth(int width){
        this.width =width;
    }
    public void setDepth(int depth){
        this.depth = depth;
    }


    public int volume(){
        return height*width*depth;
    }
    public boolean isEqualTo(Box b){
        if(b.height==height && b.width==width && b.depth==depth) return true;
        else return false;
    }
    @Override
    public String toString(){ 
        return "Height: "+height+"\nWidth: "+width+"\nDepth: "+depth+"\nVolume: "+volume();
    }
}


public class MethodOverloading {
    public static void main(String[] args) {
        // Overloading od = new Overloading();

        // od.test();
        // od.test(4);
        // od.test(4,5);
        // od.test(4.2,5.9);
        
        Box b1 = new Box(5,5);
        Box b2 = new Box(5,5);
        Box b3 = new Box(5,5,4);
        Box b4 = new Box(5,5,1);

        // System.out.println();

        // System.out.println("b1==b2: "+b2.isEqualTo(b1));
        // System.out.println("b2==b3: "+b2.isEqualTo(b3));
        // System.out.println("b2==b4: "+b2.isEqualTo(b4));


        System.out.println(b1.getDepth());
        b1.setDepth(88);
        System.out.println(b1.getDepth());
        System.out.println(b1);
        // int box_volume = b1.volume();
        // System.out.println(box_volume);
        
    }
}
