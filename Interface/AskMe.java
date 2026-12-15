package Interface;

import java.util.Random;

interface SharedConstants {
    int NO = 0;
    int YES = 1;
    int MAYBE = 2;
    int LATER = 3;
    int SOON = 4;
    int NEVER = 5;
}

class Question implements SharedConstants{

    public int ask(){

        Random rand = new Random();
        int prob = (int) (rand.nextDouble()*100);

        if (prob < 30) return NO;
        else if (prob < 60) return YES;
        else if (prob < 75) return LATER;
        else if (prob < 98) return SOON;
        else return NEVER;

    }

}


public class AskMe implements SharedConstants {
    public String answer(int prob){
        switch(prob){
            case NO: return "No";
            case YES: return "Yes";
            case LATER: return "Later";
            case SOON: return "Soon";
            default: return "Default";
        }
    }


    public static void main(String[] args) {
        Question q = new Question();
        AskMe askMe = new AskMe();

        String s;
        s = askMe.answer(q.ask());
        System.out.println(s);
        s = askMe.answer(q.ask());
        System.out.println(s);
        s = askMe.answer(q.ask());
        System.out.println(s);
    }
}

