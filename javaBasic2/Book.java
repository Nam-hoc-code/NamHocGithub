package javaBasic2;

public class Book {

    // 

    private String tieuDe;
    private int giaBia;

    // constructor
    public Book () {};
    public Book (String tieuDe, int giaBia) {
        this.tieuDe = tieuDe;
        this.giaBia = giaBia;
    }
    // setter/getter

    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    public void setGiaBia(int giaBia) {
        if (giaBia < 0) {
            System.out.println("Giá trị không hợp lệ giá bìa > 0");
        }
        else {
            this.giaBia = giaBia;
        }
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public int getGiaBia() {
        return giaBia;
    }
    
    public void printInformation() {
        System.out.println("Tieu de : " + tieuDe + " gie bia : " + giaBia);
    }



    


}
