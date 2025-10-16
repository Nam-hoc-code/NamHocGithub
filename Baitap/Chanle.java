package Baitap;

import OOP.Bank_account;

public class Chanle {
    public static void main(String[] args) {
            // String a = "1234";
            // int b = 2;
            // if (b <= a.length() -2){
            //     System.out.println(a.substring(2,a.length()));
            // }
            Bank_account user = new Bank_account();
            System.out.println("Hôm nay là ngày : "+user.getNgay());
            System.err.println("Hôm nay là ngày : " + user.name); // private
            System.err.println("Hôm nay là ngày : " + user.Ngay); // public

    
    
    }
}
