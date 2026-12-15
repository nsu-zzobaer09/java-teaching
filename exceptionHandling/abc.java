package exceptionHandling;

public class abc {
    public static void main(String[] args) {
    
        
        int a = 14;
        int b = 7;
        int c = 0;
        int d = 21;


        try{
            if(a/b==2){
                System.out.println("Valid");
            }
            if(c/b==0){
                System.out.println("Valid");
            }

            if(b/c==0){
                System.out.println("Valid");
            }
                  
            if(d/b==3){
                System.out.println("vaild");
            }
        } catch(Exception e) {
            System.out.println("exception");
            System.out.println(e);
        }


        // if(a/b==2){
        //     System.out.println("Valid");
        // }
        // if(c/b==0){
        //     System.out.println("Valid");
        // }
        // if(b/c==0){
        //     System.out.println("Valid");
        // }

  

    }
}




/*

method() throws {

    throw Exception()
}


a/b -> run
c/b -> run

try:
    b/c -> error (programme run)
catch:
    sysout(error)


d/b -> run




*/


