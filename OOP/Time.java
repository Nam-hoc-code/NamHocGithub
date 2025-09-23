package OOP;

public class Time {
    private int hour;
    private int minute;
    private int second;

    public Time(int hour, int minute, int second){
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public void setTime(int hour, int minute, int second){
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public void setHour(int hour){
        this.hour = hour;
    }

    public void setMinute(int minute){
        this.minute = minute;
    }

    public void setSecond(int second){
        this.second = second;
    }

    public int getHour(){
        return hour;
    }

    public int getMinute(){
        return minute;
    }

    public int getSecond(){
        return second;
    }

    public void nextSecond(){
        second ++;

        if (second > 59){
            second = 0;
            minute ++;
        }
        if (minute > 59){
            minute = 0;
            hour ++;
        }
        if (hour > 23){
            hour = 0;
        }
        
    }

    public void previousSecond(){
        second --;
        if (second < 0){
            second = 59;
            minute --;
        }
        if (minute < 0){
            minute = 59;
            hour --;
        }
        if (hour < 0){
            hour = 23;
        }
    }

    public void display(){
        String hour = this.hour + "";
        String minute = this.minute + "";
        String second = this.second + "";

        if (hour.length() == 1){
            hour = "0" + hour;
        }
        if (minute.length() == 1){
            minute = "0" + minute;
        }
        if (second.length() == 1){
            second = "0" + second;
        }
        System.out.println(hour + ":" + minute + ":" + second);        
    }
}
