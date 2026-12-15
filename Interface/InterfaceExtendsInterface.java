package Interface;

interface GGG{
    void ggg1();
    void ggg2();
}
interface HHH extends GGG{
    void hhh();
}


class JJJ implements HHH{

    @Override
    public void ggg1() {
        System.out.println("ggg1 method");
    }


    @Override
    public void ggg2() {
        System.out.println("ggg2 method");
    }

    @Override
    public void hhh() {
        System.out.println("hhh method");
    }

}


public class InterfaceExtendsInterface {
    public static void main(String[] args) {
        JJJ jjj = new JJJ();

        jjj.ggg1();
        jjj.ggg2();
        jjj.hhh();
    }
}
