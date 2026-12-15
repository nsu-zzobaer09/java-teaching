class Stack {
    int len;
    int [] arr;
    int tos;
    Stack(int len){
        this.len = len;
        arr = new int[len];
        tos = -1;
    }
    
    public void push(int e){
        if(tos<len-1) arr[++tos] = e;
        else System.out.println("You already inserted "+(tos+1)+" elements");
    }


    public int pop(){
        if(tos==-1){
            System.out.println("No Element Left");
            return 0;
        }
        return arr[tos--];
    }


    @Override
    public String toString(){
        for(int i=len-1;i>=0;i--){
            System.out.println("["+arr[i]+"]");
        }
        return "";
    }
}

public class Stack_Practice {
    public static void main(String[] args) {
        Stack s = new Stack(5);
        s.push(3); 
        s.push(5); 
        s.push(-32);
        s.push(53);
        s.push(54);
        s.push(23);
        System.out.println(s);

        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
    }
}



// []<-tos=4
// []<-tos=3
// []<-tos=2
// []<-tos=1
// []<-tos=0 

//arr[tos]  tos=3

//      [56][456][12][87][0]
//tos =  0    1    2   3  


//   <-tos=3
//   <-tos=2
//   <-tos=1
//   <-tos=0
//   <-tos=-1 