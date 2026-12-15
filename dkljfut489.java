public class dkljfut489 {

    
    public static void main(String[] args) {

        long Total_time = System.currentTimeMillis();
        long total_second = Total_time/1000;
        long c_second = total_second%60;
        
        long t_minute = total_second/60;
        long c_minute = t_minute%60;

        long t_hour = t_minute/60;
        long c_hour = t_hour%24;


        System.out.println(c_second);
        System.out.println(c_minute);
        System.out.println(c_hour);

    }
}
