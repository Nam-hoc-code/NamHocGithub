// package GT;
// import java.util.Scanner;
// public class leetCode28 {
//     public static int strStr(String haystack, String needle) {
//         int counter = 0; // đếm index của needle

//         for ( int i = 0; i < haystack.length(); i ++){
//             if (haystack.charAt(i) == needle.charAt(counter)){
//                 counter ++; // nếu đúng thì biến tăng 1 so sánh ký tự tiếp theo.
//             } 
//             else {
//                 if (counter > 0) {
//                     i -= counter - 1; 
//                 }
//                 counter = 0; // nếu sai reset lại biến đếm.

                
//             }

//             // kiểm tra đưa ra kết quả 
//             if (counter == needle.length()){
//                 return i - (needle.length()-1);
//             }
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String haystack = sc.nextLine();
//         String needle = sc.nextLine();
//         System.out.println(strStr(haystack, needle));

//     }
    
// }

package GT;
import java.util.Scanner;

public class leetCode28 {
    public static int strStr(String haystack, String needle) {
        if (needle == null || haystack == null) return -1;
        if (needle.length() == 0) return 0;                 // theo spec: empty needle -> 0
        if (haystack.length() < needle.length()) return -1; // không thể tìm được
            
        int counter = 0; // số ký tự của needle đã match

        for (int i = 0; i < haystack.length(); i++) {
            if (haystack.charAt(i) == needle.charAt(counter)) {
                counter++; // match tiếp ký tự tiếp theo của needle
                if (counter == needle.length()) {
                    return i - needle.length() + 1; // trả về index bắt đầu
                }
            }
            else {
                if (counter > 0) {
                    // quay về vị trí bắt đầu của lần so khớp vừa rồi,
                    // for sẽ làm i++ -> vòng tiếp theo bắt đầu từ start + 1
                    i = i - counter;
                }
                counter = 0; // reset để bắt đầu so khớp mới
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String haystack = sc.nextLine();
        String needle = sc.nextLine();
        System.out.println(strStr(haystack, needle));
    }
}




