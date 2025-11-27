package GT;
import java.util.HashMap;
public class leetcode242 {
    // đưa dữ liệu vào hash map
    public static void main(String[] args) {
        String s = "rat";
        String t = "tar";


        // Thêm một cập nhật vào hashmap
        HashMap <Character,Integer> map = new HashMap<>();
        for ( int i = 0; i < s.length(); i ++ ) {
            if ( map.containsKey(s.charAt(i)) == false ) {
                map.put(s.charAt(i), 1);
            }
            else {
                map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
            }
        }
        System.out.println(map);
        
        // kiểm tra đến các ký tự ở chuỗi t 
        int counter = 0;
        boolean test = true;
        for ( Character key : map.keySet()) {
            counter = 0;
            for ( int  i = 0; i < t.length(); i ++ ){
                if ( t.charAt(i) == key ){
                    counter ++;
                }

            }
            if ( !map.get(key).equals(counter) ){
                test = false;
                break;
            }
        }
        System.out.println(test);

    }
        
}




