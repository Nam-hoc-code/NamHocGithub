package javaBasic2;

// import java.util.InputMismatchException;
import java.util.*;

public class bai2 {
            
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
                System.out.println(" Nhap lai so > 1 ");                
            }
            catch (InputMismatchException e) {
                System.out.println("Sai kieu, Vui long nhap lai ");
                sc.nextLine();
            }        
        }

    }


    public int[] entry_Array(int[] arr) {
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Entry len of array : ");
        // int n = sc.nextInt();
        // arr = new int[arr.length];
        System.out.println("Nhap chieu dai mang : ");
        arr = new int[test_input()];

        for (int i = 0; i < arr.length; i ++){
            System.out.println("Entry value " + i);
            arr[i] = test_input(); //
        }

        return arr;
    }
    
    public void print_Array(int[] arr) {
        if (arr == null) {
           System.out.println("You not entry data for array, choose section 1 ! ");
        }
        else {
            System.out.println( Arrays.toString(arr));
        }
    }

    public void sort_Array(int [] arr) {
        if (arr == null) {
           System.out.println("You not entry data for array, choose section 1 ! ");
        }
        else {
            for (int i = 1; i < arr.length; i ++){
            int key = arr[i];
            int counter = i - 1;
            while (counter >= 0 && arr[counter] > key) {
                    arr[counter + 1] = arr[counter];
                    counter --;
            }
            arr[counter + 1] = key;
            }            
        }
    }

    public int[] insert_Array(int[] arr) {
        if (arr == null) {
           System.out.println("You not entry data for array, choose section 1 ! ");
           return arr;
        }
        else {
            Scanner sc = new Scanner(System.in);
            int p = sc.nextInt(); // phần tử mới 
            // int[] newArray = new int[arr.length * 2]; Manual copy

            // for (int i = 0; i < arr.length; i ++){
            //     newArray[i] = arr[i];
            // }
            int[] newArray = Arrays.copyOf(arr, arr.length + 1);
            newArray[arr.length] = p; // điểm cuối.

            sort_Array(newArray);
            return newArray;            
        }
    }

    public int[] mix_Array(int[] arr){
        if (arr == null) {
           System.out.println("You not entry data for array, choose section 1 ! ");
           return arr;
        }
        else {
            Scanner sc = new Scanner(System.in);
            System.out.println("Entry length second array : ");
            int len = sc.nextInt();
            int[] mix_Arr = Arrays.copyOf(arr, arr.length + len); // copy mảng arr ( mảng đầu )
            // thêm mảng 2 
            for (int i = arr.length; i < mix_Arr.length; i ++) {
                mix_Arr[i] = sc.nextInt();
            }

            sort_Array(mix_Arr);

            return mix_Arr;            
        }
    }

    public void Avg_arr(int[] arr) {
        if (arr == null) {
           System.out.println("You not entry data for array, choose section 1 ! ");
        }
        else {
            System.out.println(" Current array : " + Arrays.toString(arr));
            // tính trung bình 
            int sum = 0;
            for (int  i : arr) {
                sum += i;
            }
            // đưa ra phần tử > trung bình
            int avg = sum / arr.length;
            System.out.println(" Avarage value : " + avg);
            System.out.println("Value > Avarage value : ");
            for (int i : arr) {
                if ( i > avg ){
                    System.out.println(i);
                }
            }
        }
    } 
}
