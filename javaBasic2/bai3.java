package javaBasic2;
import java.util.*;
public class bai3 {
    // Nhập Danh Sách Học Sinh.
    Scanner sc = new Scanner(System.in);

    public String[] entry_Sinhvien(String[] hoTen,int[] diemThi) {
        for (int i = 0; i < hoTen.length; i ++) {
            System.out.println("Entry ");
            hoTen[i] = sc.nextLine();
        }
        entry_Diem(diemThi);
        return hoTen;
    }

    public int[] entry_Diem(int[] diemThi) {
        // Scanner sc = new Scanner(System.in);
        for (int i = 0; i < diemThi.length; i++) {
            diemThi[i] = sc.nextInt();
        }
        return diemThi;
    }

    // Xuất Danh Sách

    public void print_List(String[] hoTen,int[] diemThi) {
        if (hoTen == null) {
            System.out.println("Your data is emptly, choose section 1 to update ");
        }
        else {
            System.out.println(Arrays.toString(hoTen));
            System.out.println(Arrays.toString(diemThi));
        }
    }

    // Sô học sinh 
    public void sumOfStudent(String[] hoTen,int[] diemThi) {
        if (hoTen == null) {
            System.out.println("Your data is emptly, choose section 1 to update ");
        }
        else {
            System.out.println("Sum of Student : " + hoTen.length);
        }
    }

    // Sắp xếp giảm dần 
    public int[] sortStudent(int[] diemThi) {
        if (diemThi == null) {
            System.out.println("Your data is emptly, choose section 1 to update ");
            return null;
        }
        else {
            int[] arr_temp = diemThi;
            for (int i = 1; i < arr_temp.length; i++){
                int key = diemThi[i];
                int temp = i - 1 ;
                while (temp >= 0 && arr_temp[temp] < key) {
                    arr_temp[temp + 1] = arr_temp[temp];
                    temp --;
                }
            arr_temp[temp + 1] = key;
            }
            return arr_temp;
        }
    }

    public void print_SortStudent(String[] hoTen, int[] diemThi) {
        int[] arr_temp = sortStudent(diemThi);

        for (int i = 0; i < arr_temp.length; i ++) {
            for ( int j = 0; j < diemThi.length; j ++){
                if (arr_temp[i] == diemThi[j]) {
                    System.out.println("No " + i + " Name : " + hoTen[j] + " Grade : " + diemThi[j]); 
                }
            }
        }

    }

    public void searchName(String[] hoTen,int[] diemThi) {
        if (hoTen == null) {
            System.out.println("Your data is emptly, choose section 1 to update ");
        }
        else {
            System.out.println("Entry name want search : ");
            String search_name = sc.nextLine();
            for ( int i = 0; i < hoTen.length; i ++) {
                if (hoTen[i].equals(search_name)) {
                    System.out.println("Name Student : " + hoTen[i] + " Grade : " + diemThi[i]) ;
                }
            }
        }
    }

public void searchGrade(String[] hoTen, int[] diemThi) {
    if (hoTen == null || diemThi == null) {
        System.out.println("Your data is empty, choose section 1 to update.");
        return;
    }

    for (int i = 0; i < diemThi.length; i++) {
        if (diemThi[i] >= 8) {
            System.out.println(hoTen[i] + " : Grade A");
        } else if (diemThi[i] >= 6) {
            System.out.println(hoTen[i] + " : Grade B");
        } else if (diemThi[i] >= 4) {
            System.out.println(hoTen[i] + " : Grade C");
        } else {
            System.out.println(hoTen[i] + " : Grade D");
        }
    }
}
}


