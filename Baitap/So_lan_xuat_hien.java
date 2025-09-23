package Baitap;

import java.util.Scanner;
public class So_lan_xuat_hien{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("n : ");
        int n = sc.nextInt();
        int[] a = new int[n];
        
        for (int i = 0; i < n; i ++) {
            System.out.print(i+": ");
            a[i] = sc.nextInt();
        }
        // sắp xếp.
        for (int key = 1; key< n; key ++){
            int temp = a[key];
            int j = key - 1;
            while (j >= 0 && a[j] > temp){
                a[j + 1] = a[j];
                j -= 1;
            }
            a[j + 1] = temp;
        }
        // mảng sau sắp xếp là : 1, 1, 3, 4
        int i = 0;
        while ( i < n ){
            int count = 1;
            int  j = i + 1;
            while (j < n && a[j] == a[i]){ // 1 1 <-(j = 1) 3 <-(j = 2 stop here)
                count ++;
                j ++;
            }
            System.out.print(a[i] +  " - " + count + "; ");
            i = j; // i = j = 2
        }
        }
}
    
