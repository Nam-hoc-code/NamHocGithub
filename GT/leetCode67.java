package GT;

import java.util.Arrays;

public class leetCode67 {
    public static  String addBinary(String a, String b) {
        int lenStringA = a.length(),lenStringB = b.length();
        int max = (lenStringA >= lenStringB) ? lenStringA : lenStringB;
        int min = (lenStringA <= lenStringB) ? lenStringA : lenStringB;
        Character[] arrayResult = new Character[max + 1];
        Character residual = '0';
        int counter = 0;
        for (int i = min - 1; i >= 0; i --) {
            if ((a.charAt(i) == '1' && b.charAt(i) == '1')
              ||(a.charAt(i) == '1' && residual == '1' )
              ||(b.charAt(i) == '1' && residual == '1' )) {
                residual = '1';
                arrayResult[counter] = '0'; 
            }
            else if (a.charAt(i) == '0' && b.charAt(i) == '0' && residual == '0') {
                arrayResult[counter] = '0';
            }
            else if (a.charAt(i) == '1' && b.charAt(i) == '1' && residual == '1') {
                residual = '1';
                arrayResult[counter] = '1';
            }            
            else {
                residual = '0';
                arrayResult[counter] = '1';
            }
            counter ++;
        }

        // if ()
        // xữ lý chuỗi còn lại 

        return Arrays.toString(arrayResult);
    }
    public static void main(String[] args) {
        String a = "1010";
        String b = "1011";
        System.out.println(addBinary(a, b));
    }
}


// public class leetCode67 {
//     public static String addBinary(String a, String b) {
//         StringBuilder result = new StringBuilder();
//         int i = a.length() - 1;
//         int j = b.length() - 1;
//         int carry = 0;

//         while (i >= 0 || j >= 0 || carry == 1) {
//             int sum = carry;

//             if (i >= 0) sum += a.charAt(i--) - '0';
//             if (j >= 0) sum += b.charAt(j--) - '0';

//             result.append(sum % 2);  // bit
//             carry = sum / 2;         // nhớ
//         }

//         return result.reverse().toString();
//     }

//     public static void main(String[] args) {
//         String a = "1010";
//         String b = "1011";
//         System.out.println(addBinary(a, b));  // -> 10101
//     }
// }

