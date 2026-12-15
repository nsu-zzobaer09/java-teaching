class Box{
    double height, width, depth;
    Box(double height, double width, double depth){
        this.height = height;
        this.width = width;
        this.depth = depth;
    }

    void getVolume(){
        System.out.println("Volume of the box is: "+(height*width*depth));
    }


    @Override
    public String toString(){
        return "Height:"+height+" width: "+width+ " depth: "+depth;
    }
}

class BoxWeight extends Box{
    double weight;
    BoxWeight(double height, double width, double depth,double weight){
        super(height, width, depth);
        this.weight = weight;
    }

    @Override
    public String toString(){
        return super.toString()+" weight: "+weight;
    }
}


public class BOXBOX {
    public static void main(String[] args) {
        BoxWeight Box1 = new BoxWeight(23, 34, 21, 100);
        Box mainBox1 = new Box(23,562,1);

        System.out.println(Box1);
        Box1.getVolume();


        System.out.println(mainBox1);
        mainBox1.getVolume();
        
        mainBox1 = Box1;
        // System.out.println(mainBox1.weight);
        System.out.println(mainBox1);
        mainBox1.getVolume();

    }
}
