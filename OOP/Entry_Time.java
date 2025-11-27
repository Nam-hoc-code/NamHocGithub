package OOP;

public class Entry_Time {
    public static void main(String[] args){

        Time t = new Time(12, 1, 1);
        t.setTime(23, 59, 59);
        t.nextSecond();
        System.out.println(t.toString());
        t.nextSecond();
        System.out.println(t.toString());
        t.nextSecond();
        System.out.println(t.toString());
        // t.setTime(7,0,0);
        t.previousSecond();
        System.out.println(t.toString());
    }
}
