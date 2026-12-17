package exceptionHandling;

class InvalidRadiusException extends Exception{
    InvalidRadiusException(String msg){
        super(msg);
    }
}


class Circle{

    private double radius=1;
    private String color;

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) throws InvalidRadiusException {
        
        if(radius >=0) this.radius = radius;
        else throw new InvalidRadiusException("Radius cant be negative");
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    public void creatObject(String color, double radius) throws InvalidRadiusException{
        setRadius(radius);
        setColor(color);
    }
    public void getObject(){
        System.out.println("Circle color: "+this.getColor() + " Radius: "+this.getRadius());
    }

}




public class RadiusException {
    public static void main(String[] args) {
    
        
        Circle c1;
        Circle c2;
        Circle c3;
        Circle c4;
        
        c1 = new Circle();
        c2 = new Circle();
        c3 = new Circle();
        c4 = new Circle();


        try{

            c1.creatObject("Pink", 23);
            c2.creatObject("White", 23.55);
            c3.creatObject("Pink", -11);
            c4.creatObject("Pink", 0);

        }catch(Exception e){
            System.out.println(e);
        }finally{
            System.out.println("Executes Finally");
        }
    
        c1.getObject();
        c2.getObject();
        c3.getObject();
        c4.getObject();

    }
}




// page 43