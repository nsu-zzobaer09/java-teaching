class AKDJ{
    int i,j;
    double k;

    int sum(int a,int b){
        i=a;j=b;

        return i+j;
    }


    // double sum(int a,int b, double c){
    //     i=a;j=b; k=c; 

    //     return i+j+k;
    // }
}



class AJKP extends AKDJ{
    double sum(int a, int b, double c){
        return a+b+c;
    }
}


public class kjdfkljadklfjadfkl {

    public static void main(String[] args) {
        AJKP ajkp = new AJKP();
        System.out.println(ajkp.sum(23,52,11.1));

    }
    
}


