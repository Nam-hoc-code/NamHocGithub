package CuaHangDVD;

public class DVD {
    private int idDvd;
    private String nameDvd;
    private String nameSinger;
    private float price;
    // biến số lượng 

    // constructor
    public DVD() {
        this.idDvd = 0;
        this.nameDvd = "Name of Dvd";
        this.nameSinger = "Name of Singer";
        this.price = 0;
    }

    public DVD(int idDvd, String nameSinger, int price) {
        this.idDvd = idDvd;
        this.nameSinger = nameSinger;
        this.price = price;
    }

    public DVD(int idDvd, String nameDvd, String nameSinger, float price) {
        this.idDvd = idDvd;
        this.nameDvd = nameDvd;
        this.nameSinger = nameSinger;
        this.price = price;
    }

    //seter,getter

    public void setIdDvd(int idDvd) {
        this.idDvd = idDvd;
    }

    public void setNameDvd(String nameDvd) {
        this.nameDvd = nameDvd;
    }

    public void setNameSinger(String nameSinger) {
        this.nameSinger = nameSinger;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getIdDvd() {
        return idDvd;
    }

    public String getNameDvd() {
        return nameDvd;
    }

    public String getNameSinger() {
        return nameSinger;
    }

    public float getPrice() {
        return price;
    }

    // tìm kiếm đĩa (theo tên ca sĩ, theo tên bài hát)

    
    // nhập đĩa
    // tính tiền 
    // thanh toán
    // --> Phân tích ra giấy với trong một quá trinh mua hàng sẽ có những đối tượng tham gia.
}
