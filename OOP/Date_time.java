package OOP;

public class Date_time {

    private int year;
    private int mouth;
    private int day;

    public Date_time (){
        this.year = 2000;
        this.mouth = 1;
        this.day = 1;
    }

    public Date_time (int year, int mouth, int day) {
        this.year = year;
        this.mouth = mouth;
        this.day = day;
    }

    public Date_time (int mouth, int day) {
        this.mouth = mouth;
        this.day = day;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return mouth;
    }

    public int getDay() {
        return day;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setMouth(int mouth) {
        this.mouth = mouth;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public String toString() {
        return "Year : " + year + "Mouth : " + mouth + "Day : " + day;
    }

    public void setDate(int year, int mouth, int day) { 
        this.year = year;
        this.mouth = mouth;
        this.day = day;
    }
    
    
}
