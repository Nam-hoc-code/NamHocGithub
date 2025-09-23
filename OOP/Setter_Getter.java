package OOP;
// ví dụ nhập điểm GPA.
public class Setter_Getter {   
    private double gpa;

    public void setGPA(double gpa){
        if(gpa >= 0 && gpa <= 10){
            this.gpa = gpa;
            System.out.println("gpa is save");
        }
        else{
            System.out.println("gpa is invalid !");
        }
    }

    public double getGPA(){
        return gpa;
    }
}   
