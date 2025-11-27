package QuanLyDVD;
// import 

import java.util.*;

public class QuanlyDVD {

public int test_input() {
        Scanner sc = new Scanner(System.in);
        int i;
        while (true) { 
            try {
                System.out.println("Entry number : ");
                i = sc.nextInt();
                if (i > 0) {
                    return i;
                }
                System.out.println("Nhap lai so > 0 ");                
            }
            catch (InputMismatchException e) {
                System.out.println("Sai kieu, vui long nhap lai");
                sc.nextLine();
            }        
        }
    }



public void nhapDs_DVD(ArrayList<DVD> ds) {
    System.out.println("Entry so luong DVD: ");
    int sl = test_input();
    for ( int i = 0; i < sl; i ++ ) {
        DVD dvd = new DVD();
        dvd.nhap_DVD(ds);
        ds.add(dvd);
    }
}

public void xuatDs_DVD(ArrayList<DVD> ds) {
        if (ds.isEmpty()) {
            System.out.println("List is empty.");
        }
        else {
            System.out.println("Danh sach DVD : ");
            System.out.println("|    ID    |        NameCD        |    Singer    |    Number of Songs    |      Price       |    ");
            for (int i = 0; i < ds.size(); i ++) {
                ds.get(i).XuatDVD();
            }
        }
    }

public void Print_numberof_songs(ArrayList<DVD> ds) {
    int sum = 0;
    for (DVD cd : ds) {
        sum ++;
    }
    System.out.println("Số lượng CD : " + sum);
}

public void Searchsongfromsinger(ArrayList<DVD>ds) {
    DVD cd = new DVD();
    String name = cd.testInput_NameSinger();
    for (DVD dvd : ds) {
         if (name.equalsIgnoreCase(dvd.getSinger())) {
                System.out.println(dvd.getNameCD());
     }
   }
}

}




