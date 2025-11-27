package GT;
import java.util.*;
public class leetCode49_quicksort {
    public static int partition(StringBuffer StrB,int left,int right) {
        int pivot  = StrB.charAt(right);
        int l = left;
        int r = right;
        while (true) {
            while ( l < r && StrB.charAt(l) <= pivot) {
                l ++ ; 
            }
            while ( l < r && StrB.charAt(r) >= pivot) {
                r -- ;
            }
            if (l < r) {
                // StringBuffer dùng biến tạm sẽ bị ( The left-hand side of an assignment must be a variable )
                char temp = StrB.charAt(r);
                StrB.setCharAt(r, StrB.charAt(l)); // đổi giá trị ở vị trí r với giá trị  StrB.charAt(l)
                StrB.setCharAt(l, temp);

            }
            else {
                break;
            }
        }
        // char temp = arr_char[right];
        // arr_char[right] = arr_char[l];
        // arr_char[l] = temp;
        char temp = StrB.charAt(right);
        StrB.setCharAt(right, StrB.charAt(l));
        StrB.setCharAt(l, temp);
        return l;
    }

    public static void quick_Sort(StringBuffer StrB, int left, int right) {
        if (left < right) {
            int pi = partition(StrB, left, right);
            quick_Sort(StrB, left, pi - 1);
            quick_Sort(StrB, pi + 1, right);
        }
    }
    
    public static void main(String[] args) {
        // // char[] arr_char = {'d','e','d','v','o','u'};
        // StringBuffer StrB = new StringBuffer("arranged");
        // int left = 0;
        // int right = StrB.length() -1 ;
        // quick_Sort(StrB, left, right);
        // // String new_str = new String(arr_char);
        // // System.out.println(new_str);
        // System.out.println(StrB);

        StringBuffer[] arr_StrB = { // Khởi tạo giá trí mảng String Buffer
           new StringBuffer ("eat"),
           new StringBuffer ("tea"),
           new StringBuffer ("tan"),
           new StringBuffer ("ate"),
           new StringBuffer ("nat"),
           new StringBuffer ("bat")
        };
        
        Map<String,List<StringBuffer>> hashmap = new HashMap<>();
        
        for (StringBuffer StrB : arr_StrB) {
            StringBuffer temp = StrB;
            System.out.print(temp + "  ");

            // sắp xếp
            int left = 0;
            int right = StrB.length() - 1;
            quick_Sort(StrB, left, right);
            // System.out.println(StrB);
            
            // thêm vào hash map
            String Str = StrB.toString();
            if (hashmap.containsKey(Str) == false) {
                hashmap.put(Str, new ArrayList<>()); // key, arraylist[]
                hashmap.get(Str).add(temp); 
            }
            else {
                hashmap.get(Str).add(temp);
            }
        }
        // Đưa kết quả
        System.out.println(new ArrayList<>(hashmap.values())); 
    }
}
