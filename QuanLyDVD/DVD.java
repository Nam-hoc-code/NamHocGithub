package QuanLyDVD;
// package Baitap.CD;

// import java.lang.reflect.Array;
import java.util.*;

public class DVD {
    int IdCD;
    String NameCD;
    String Singer;
    int Songs;
    float Price;

    Scanner sc = new Scanner(System.in);

    public String getNameCD() {
        return NameCD;
    }

    public int getIdCD() {
        return IdCD;
    }

    public String getSinger() {
        return Singer;
    }

    public int testInput_IdCD(ArrayList<DVD> ds) {
        Scanner sc = new Scanner(System.in);
        int i;
        while (true) { 
            try {
                System.out.println("Entry number ID CD : ");
                i = sc.nextInt();
                
                if (i < 0) {
                    System.out.println("Entry Id > 0");
                    continue;
                }

                boolean exist = false;
                for (int j = 0; j < ds.size(); j ++) {
                    int test = ds.get(i).getIdCD();
                    if (test == i) {
                        exist = true;
                        break;
                    }
                }

                if (exist) {
                    System.out.println("Id CD already exist");
                    continue;
                }
                return IdCD;
            }
            catch (InputMismatchException e) {
                System.out.println("Sai kieu, vui long nhap lai");
                sc.nextLine();
            }        
        }
    }

public String testInput_NameCD(ArrayList<DVD> ds) {
        Scanner sc = new Scanner(System.in);
        String NameCD;

        while (true) {
            try {
                System.out.println("Entry Name CD :");
                NameCD = sc.nextLine();

                if (NameCD.isEmpty()) {
                    System.out.println("Name CD must not empty");
                    continue;
                }

                boolean exist = false;
                for (int i = 0; i < ds.size(); i++) {
                    String temp = ds.get(i).getNameCD();
                    if (temp.equalsIgnoreCase(NameCD)) {
                        exist = true;
                        break;
                    }
                }

                if (exist) {
                    System.out.println("Name CD already exist.");
                    continue;
                }

                return NameCD;

            } catch (Exception e) {
                System.out.println("Error Please enter again");
                sc.nextLine();
            }
        }
    }

public String testInput_NameSinger() {
    String s = "";
    while (true) { 
        try {
            System.out.println("Entry name singer: ");
            s = sc.nextLine();
            if (s.isEmpty()) {
                System.out.println("Name must not empty");
            }
            else if (!s.matches("[\\p{L}\\s]+")){
                System.out.println("Name not contain special characters");
            }
            else{
                return s;
            }
        }
        catch (Exception e) {
            System.out.println("Found");
        }
        return s;            
    }
}


public int testInput_Songs() {
        Scanner sc = new Scanner(System.in);
        int IdCD;
        while (true) { 
            try {
                System.out.println("Entry numbers of songs : ");
                IdCD = sc.nextInt();
                
                if (IdCD < 0) {
                    System.out.println("Entry numbers of song > 0");
                    continue;
                }
                return IdCD;
            }
            catch (InputMismatchException e) {
                System.out.println("Found type, entry again please");
                sc.nextLine();
            }        
        }
        
}       

public float testInput_Price() {
        Scanner sc = new Scanner(System.in);
        float price;
        while (true) { 
            try {
                System.out.println("Entry price : ");
                price = sc.nextInt();
                
                if (price < 0) {
                    System.out.println("Entry numbers of song > 0");
                    continue;
                }

                return price;
            } catch (InputMismatchException e) {
                System.out.println("Found type, entry again please");
                sc.nextLine();
            }
        }
}

public void XuatDVD() {
    System.out.println( this.IdCD + "    " + this.NameCD + "          " + this.Singer + "        " + this.Songs + "            " + this.Price );
}

public void nhap_DVD(ArrayList<DVD> ds) {
    this.IdCD = testInput_IdCD(ds);
    this.NameCD = testInput_NameCD(ds);
    this.Singer = testInput_NameSinger();
    this.Songs = testInput_Songs();
    this.Price = testInput_Price();
}

}
