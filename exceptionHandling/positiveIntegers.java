package exceptionHandling;

import java.util.Scanner;

class NegativeValueException extends Exception{
    NegativeValueException(){
        super("Exception cant be negative");
    }
}

class calculateSum{
    int tsum =0;
    public int CSum() throws NegativeValueException{


        Scanner sc = new Scanner(System.in);


        int val = sc.nextInt();

        if(val<0){
            throw new NegativeValueException();
        } else {
            tsum +=val;

        }


        return tsum;
    }
}


public class positiveIntegers {


    public static void main(String[] args) {
        
        calculateSum CalSum = new calculateSum();


        for(int i=0;i<5;){
            try{
                CalSum.CSum();
                i++;
            }catch(Exception e){
                System.out.println(e);
            }
        }

        System.out.println(CalSum.tsum);
    }
    
}




/*

    1. 10 input
    2. negative hoile exception throw
    3. sum

*/