package Basic_Java;
//     public static void main(String[] args) {
//         String [] pkm = {"PI","KA","CHU"};

import java.util.Arrays;

//         pkm[0] = "YO"; // 
//         System.out.println("Fisrt element : " + pkm[0]);

//         System.out.println("length array : " + pkm.length); // chiều dài

//         System.out.println("HHHHHHH" + pkm); //

//         System.out.println("HHHHHHH" + Arrays.toString(pkm)); // Arrays.toString giúp hiện Arrays (import thư viện Arrays)

//         // duyệt từng phần tử
//         for (int i = 2 ; i <= pkm.length; i--){
//             System.out.println(pkm[i]);
//         }
//     }
// }
// Sort 
public class Array {
    public static void main(String[] args) {
        // int temp = 0;
        int [] a = {3,1,43,2,8,0};
        System.out.println("length a :" + a.length );
        for (int i = 0 ; i < a.length-1; i ++) {
            for (int j = i + 1; j < a.length ; j ++){
                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;

                }
            }
        }
        System.out.println("Arrays : " + Arrays.toString(a));
    }
}