package Basic_Java;
// For loop
public class Loop {
    public static void main(String[] args) {
            for (int i = 0; i < 5 ; i ++){
                if (i == 2) {
                    // continue; // bỏ qua khi i bằng 2 nhưng không kết thúc vòng lặp
                    break; // dừng vòng lặp tại điều kiện của if
                }
                System.out.println(i);
            }
        }
    }

//While do / While loop
// public class Loop {
//     public static void main(String[] args) {
//         int i = 1;
//         while (i < 6) { // điều kiện đúng mới chạy 
//             System.out.println(i);
//             i ++;
//         }
//         System.out.println("----------------");
//         int k = 1;
//         do { // đk đúng hay sai vẫn chạy ít nhất một lần
//             System.out.println(k);
//             k ++;
//         } while ( k <= 5);
//     }    
// }
