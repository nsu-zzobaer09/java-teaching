class Factorial{
    public int fact(int f){
        if(f == 1) return 1;
        return f*fact(f-1);
    }
}


public class Recursion {
    public static void main(String[] args) {
        Factorial f = new Factorial();
        int f_val = f.fact(4);
        System.out.println(f_val);



        String s1 = "daiyan";
        String s2 = "Daiyan";

        if(s1==s2){
            System.out.println("s1==s2");
        }else System.out.println("Not equal");
        if(s1.equals(s2)){
            System.out.println("s1==s2");
        }else System.out.println("Not equal");


    }
}


// 4! = 4*3*2*1 

/*
    fact(4) -> 4*6
                  3*2
                     2*1
                        return 1

*/

