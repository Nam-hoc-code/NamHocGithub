package MyLibrary;

import java.util.Scanner;

public class MyTestInput {
    // 
    // public String testInputText() {
    //     Scanner sc = new Scanner(System.in);
    //     String Str;
    //     try {
    //         Str = sc.nextLine();
    //         if ()
    //     } catch (Exception e) {
    //     }
        // String Str = sc.nextLine();

    public static int testInputInt(int chiSoCu) {
        Scanner sc = new Scanner(System.in);
        int i;
        while (true) { 
            try {
                System.out.println("Entry value : ");
                i = sc.nextInt();
                if (i < chiSoCu && i > 0) {

                }
            } catch (Exception e) {
            }
        }
    }
        
}

