package GT;

import java.util.*;

public class leetCode49 {
    // xử lý đầu vào 
    public static List<List<String>> groupAnagrams(String[] strs) {
        // hashmap 
        Map <String,List<String>> hashmap = new HashMap<>();

        for ( String s : strs ){
                // sắp xếp 
                char[] arr_char = s.toCharArray(); 

                Arrays.sort(arr_char);
                String new_str = new String(arr_char);

            // String new_str = arr_char.toString(); 
        
            if (hashmap.containsKey(new_str) == false) { // nếu new_str ko tồn tại trong hashmap thì thêm key, và arraylist
                hashmap.put(new_str, new ArrayList<>());
                hashmap.get(new_str).add(s);
            }
            else{ 
                hashmap.get(new_str).add(s);
            }
        }

        return new ArrayList<>(hashmap.values());

    }

    public static void main(String[] args) {
        String[] strs = {"eat","tea","cake","keca","ak","ka","candy","dycan"};
        System.out.println(groupAnagrams(strs));
    }

}
