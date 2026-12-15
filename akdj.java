import java.util.Scanner;

public class akdj {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);    
        String s = sc.nextLine();
        int counter =0;
        s = s.toLowerCase();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='a'&&s.charAt(i)!='e'&&s.charAt(i)!='i'&&s.charAt(i)!='o'&&s.charAt(i)!='u'){
                counter++;
            }
        }
        System.out.println(counter);
    }
}


// String s = "jjfALHsvKauiw" output:4
// a e i o u
// s.charAt(i)

