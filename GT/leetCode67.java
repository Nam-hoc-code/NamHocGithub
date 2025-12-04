package GT;

// Chuyển đổi nhị phân với kiểu dự liệu truyền vào là chuỗi

public class leetCode67 {
    public static  String addBinary(String a, String b) {
        StringBuilder Result = new StringBuilder();
        int lengthA = a.length() - 1;
        int lengthB = b.length() - 1;
        int carry = 0;
        
        while (lengthA >= 0 || lengthB >= 0 || carry == 1) {
            int sum = carry; 
            // carry (1) + a (1 (49)) - b ( 0 (48)) = 2; carry (0) + 0 (48) - 0 (48) = 0; 
            // cách cộng tương tự với một số trường hợp khác

            if (lengthA >= 0 ) { // Bảng mã ASCII : '0' = 48, '1' = 49
                sum += a.charAt(lengthA --) - '0'; // lấy và cộng giá trị a tương tự với b
            }              
            if (lengthB >= 0) {
                sum += b.charAt(lengthB --) - '0';
            }
            // các trường hợp 
            // sum = 3 (carry = 1, append = 1)
            // sum = 2 (carry = 1, append = 0)
            // sum = 1 (carry = 0, append = 1)
            // sum = 0 (carry = 0, append = 0)

            carry = sum / 2;
            Result.append(sum % 2);

        }
        return Result.reverse().toString();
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

